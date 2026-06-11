
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class LogAnalyzer {

    // constats
    private static final Duration WINDOW_SIZE = Duration.ofMinutes(10);
    private static final int ERROR_THRESHOLD = 3;
    private static final int TOP_N_MESSAGES = 5;
    private static final int MAX_MESSAGE_DISPLAY = 42; // truncate long messages in report
    private static final int MESSAGES_MAP_LIMIT = 1000; //memory safety cap

    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    // results container which holds data collected during log processing
    static class Result {
        final Map<String, Integer> levelCounts; //insertion order for display
        final Map<String, Integer> messageCounts;
        final boolean earlyExit;
        final String alertTimeStamp;
        final int alertWindowSize;

        Result(Map<String, Integer> levelCounts,
               Map<String, Integer> messageCounts,
               boolean earlyExit,
               String alertTimeStamp,
               int alertWindowSize) {
            this.levelCounts = levelCounts;
            this.messageCounts = messageCounts;
            this.earlyExit = earlyExit;
            this.alertWindowSize = alertWindowSize;
            this.alertTimeStamp = alertTimeStamp;
        }
    }

    //time stamp parser
    static LocalDateTime parserTimeStamp(String tsStr) {
        String normalised = tsStr.endsWith("Z")
                ? tsStr.substring(0, tsStr.length() - 1)
                : tsStr;
        int dotIndex = normalised.indexOf("."); // this looks for the millisecond
        if (dotIndex != -1) { // this ignores the decimals or the milliseconds
            normalised = normalised.substring(0, dotIndex);
        }
        return LocalDateTime.parse(normalised, TIMESTAMP_FORMAT); // returns the remaining text into java date object
    }

    // line parser
    static String[] parserLogLine(String line) {
        String[] parts = line.split("\\s+", 3); // handles multiple spaces between words and shows the limit
        return (parts.length < 3) ? null : parts;
    }

    // error burst detector
    static boolean checkErrorBurst(
            ArrayDeque<LocalDateTime> errorWindow,
            LocalDateTime currentTime,
            int lineNumber,
            PrintStream err) { // main method
        while (!errorWindow.isEmpty() && Duration.between(errorWindow.peekFirst(), currentTime).compareTo(WINDOW_SIZE) > 0) { // sliding window cleanup
            errorWindow.pollFirst(); // adding the new error
        }

        errorWindow.addLast(currentTime);

        if (errorWindow.size() >= ERROR_THRESHOLD) {
            err.printf("[ALERT]%d errors in %d-minute window ending at %s (line %d)%n",
                    errorWindow.size(),
                    WINDOW_SIZE.toMinutes(),
                    currentTime,
                    lineNumber);
            return true;
        }
        return false;
    }

    // memory safe message tracker
    static void trackMessage(Map<String, Integer> messageCounts, String message) {
        messageCounts.merge(message, 1, Integer::sum);// if message is new it adds it to the map with a count of 1

        if (messageCounts.size() > MESSAGES_MAP_LIMIT) { // prevents map from growing forever if it exceeds limit it triggers a cleanup
            String leastFrequent = Collections.min(messageCounts.entrySet(), Map.Entry.comparingByValue()).getKey();
            messageCounts.remove(leastFrequent); // deletes the last frequency
        }
    }

    // top n extractor (min heap)
    static List<Map.Entry<String, Integer>> topMessages(Map<String, Integer> messageCounts, int n) {
        PriorityQueue<Map.Entry<String, Integer>> minHeap = new PriorityQueue<>(Map.Entry.comparingByValue());
        for (Map.Entry<String, Integer> entry : messageCounts.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > n) {
                minHeap.poll();// evicts the lowest count entry
            }
        }
        List<Map.Entry<String, Integer>> result = new ArrayList<>(minHeap);
        result.sort((a, b) -> b.getValue() - a.getValue());
        return result;
    }

    //processing loop
    static Result processLogs(BufferedReader reader, PrintStream err) throws Exception{
        Map<String, Integer> levelCounts = new LinkedHashMap<>();
        Map<String, Integer> messageCounts = new HashMap<>();
        ArrayDeque<LocalDateTime> errorWindow = new ArrayDeque<>();

        boolean earlyExit = false;
        String alertTimeStamp = "";
        int lineNumber = 0;

        String rawLine;
        while((rawLine = reader.readLine()) != null){
            String line = rawLine.strip();
            if (line.isEmpty()) continue;
            lineNumber++;

            // parse the line into its three fields
            String[] parts = parserLogLine(line);
            if (parts == null) {
                err.printf("[WARN] Malformed line %d - skipped: skipped: %s%n", lineNumber, line);
                continue;
            }

            String timestampStr = parts[0];
            String level = parts[1].toUpperCase();
            String message = parts[2];

            // parse the timestamp
            LocalDateTime timestamp;
            try {
                timestamp = parserTimeStamp(timestampStr);
            } catch (DateTimeParseException e) {
                err.printf("[WARN] bad timestamp on line %d (%s) - skipped%n", lineNumber, timestampStr);
                continue;
            }

            //Accumulate level counts
            levelCounts.merge(level, 1, Integer::sum);

            //track message frequency with memory cap
            trackMessage(messageCounts, message);

            // sliding window error burst detection
            if ("ERROR".equals(level)){
                if (checkErrorBurst(errorWindow, timestamp, lineNumber,err)){
                    alertTimeStamp = timestamp.toString();
                    earlyExit = true;
                    break;
                }
            }
        }
        return new Result(levelCounts, messageCounts, earlyExit, alertTimeStamp, (int)WINDOW_SIZE.toMinutes());
    }

    //report printer
    static void printReport(Result result, PrintStream out, PrintStream err){

        //Header
        out.println("||---------------------------||");
        out.println("||    LOG ANALYSIS REPORT    ||");
        out.println("||---------------------------||");

        //early termination notice
        if (result.earlyExit) {
            out.printf("%n ALERT: %d errors within a %d-minute window%n", ERROR_THRESHOLD, result.alertWindowSize);
            out.printf("window ended at: %s%n", result.alertTimeStamp);
            out.println("processing stopped early");
        }

        //level counts table
        out.println("\n log level counts");
        out.println("|---------|-------|");
        out.println("|level    | count |");
        out.println("|---------|-------|");

        for (Map.Entry<String, Integer> e : result.levelCounts.entrySet()){
            System.out.printf("| %-11s | %-6d |%n", e.getKey(),e.getValue());
        }
        System.out.println("|--------|-------|");

        // top N messages table
        List<Map.Entry<String, Integer>> topMessages = topMessages(result.messageCounts, TOP_N_MESSAGES);

        out.printf("%n top %d repeating messages%n", TOP_N_MESSAGES);
        out.println("|--------|-----------------|");
        out.println("| count  |  message        |");
        out.println("|--------|-----------------|");

        for (Map.Entry<String, Integer> e : topMessages) {
            String msg = e.getKey().length() > MAX_MESSAGE_DISPLAY
                    ? e.getKey().substring(0, MAX_MESSAGE_DISPLAY - 3) + ".."
                    : e.getKey();
            out.printf(" | %-6d | %-42s |%n", e.getValue(), msg);
        }
        System.out.println("|---------|------------------|");

        //footer note
        if (!result.earlyExit){
            err.printf("%nNo burst of %d errors within any %d-minute window detected.%n", ERROR_THRESHOLD, result.alertWindowSize);
        }

    }

    //main method
    public static void main(String[]args) throws Exception{
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))){
            Result result = processLogs(reader, System.err);
            printReport(result, System.out, System.err);
        }
    }
}
