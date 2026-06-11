import java.util.*;

public class PalindromeCheck {

    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left)))  left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) !=
                    Character.toLowerCase(s.charAt(right))) return false;
            left++; right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> palindromes    = new ArrayList<>();
        List<String> nonPalindromes = new ArrayList<>();

        System.out.println(" Palindrome Word Checker ");
        System.out.println("Paste your words below (one word per line).");
        System.out.println("Type DONE and press Enter when finished:\n");

        StringBuilder sb = new StringBuilder();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("DONE")) break;
            sb.append(line).append(" ");
        }

        String[] words = sb.toString().trim().split("\\s+");

        long startTime = System.currentTimeMillis();

        for (String word : words) {
            if (word.isEmpty()) continue;
            if (isPalindrome(word)) {
                palindromes.add(word);
            } else {
                nonPalindromes.add(word);
            }
        }

        long endTime = System.currentTimeMillis();

        System.out.println(" Results");
        System.out.println("Total words checked : " + words.length);
        System.out.println("Time taken          : " + (endTime - startTime) + " ms");

        System.out.println("\n✔ Palindrome words (" + palindromes.size() + "):");
        if (palindromes.isEmpty()) {
            System.out.println("   None found.");
        } else {
            for (String w : palindromes) {
                System.out.println("   - " + w);
            }
        }

        System.out.println("\n✘ Non-palindrome words (" + nonPalindromes.size() + "):");
        if (nonPalindromes.isEmpty()) {
            System.out.println("   None found.");
        } else {
            for (String w : nonPalindromes) {
                System.out.println("   - " + w);
            }
        }

        scanner.close();
    }
}