import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class VoteBlock {
    String previousHash;
    String candidate;
    String voterDigitalToken;
    Long timeStamp;
    String currentHash;

    public VoteBlock(String candidate, String voterToken, String lastHash) {
        this.candidate = candidate;
        this.voterDigitalToken = voterToken;
        this.previousHash = lastHash;
        this.timeStamp = System.currentTimeMillis();
        this.currentHash = generateHash();
    }

    String generateHash() {
        String dataToHash = previousHash + timeStamp + candidate + voterDigitalToken;
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashByte = digest.digest(dataToHash.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashByte) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA 256 not found", e);
        }
    }

    public String getCurrentHash() {
        return currentHash;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public String getCandidate() {
        return candidate;
    }

    public static class VotingSystem {
        private List<VoteBlock> blockChain;
        private Set<String> votedVoters;
        private List<String> registeredVoters;

        public VotingSystem() {
            this.blockChain = new ArrayList<>();
            this.votedVoters = new HashSet<>();
            this.registeredVoters = new ArrayList<>();
        }

        public String castVote(String voterId, String selectedCandidate) {
            if (!registeredVoters.contains(voterId)) {
                return "Access denied: not a registered voter";
            }
            if (votedVoters.contains(voterId)) {
                return "Error: vote already cast";
            }
            String lastHash = "0";
            if (!blockChain.isEmpty()) {
                lastHash = blockChain.get(blockChain.size() - 1).getCurrentHash();
            }

            //creating and securing the new vote
            VoteBlock newVote = new VoteBlock(selectedCandidate, voterId, lastHash);

            //commit to ledger
            blockChain.add(newVote);
            votedVoters.add(voterId);
            return "Success. vote recorded. ";
        }

        public String validateResults() {
            for (int i = 1; i < blockChain.size(); i++) {
                VoteBlock currentBlock = blockChain.get(i);
                VoteBlock previousBlock = blockChain.get(i - 1);

                // checking if the data has been changed

                if (!currentBlock.getCurrentHash().equals(currentBlock.generateHash())) {
                    return "Alert! data corrupted at block " + i;
                }
                if (!currentBlock.getPreviousHash().equals(previousBlock.getCurrentHash())) {
                    return "Alert! chain broken at block" + i;
                }
            }
            return "results verified";
        }
    }

    //main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<VoteBlock> blockChain = new ArrayList<>();
        Set<String> votedVoters = new HashSet<>();
        Set<String> registeredVoters = new HashSet<>();

        System.out.println("manual voter registration");
        boolean registering = true;
        while (registering) {
            System.out.println("Enter name or ID number to register");
            String inputEntry = scanner.nextLine();

            if (inputEntry.equals("START")) {
                registering = false;
                break;
            }
            if (!registeredVoters.contains(inputEntry)) {
                registeredVoters.add(inputEntry);
                System.out.println("Registered: " + inputEntry);
            } else {
                System.out.println("Notice: This id already registered.");
            }
        }

        System.out.println("voting session is active");
        boolean sessionActive = true;
        while (sessionActive) {
            System.out.println("please enter registered name/ id number or press close to end ");
            String voterId = scanner.nextLine();

            if (voterId.equals("CLOSE")) {
                sessionActive = false;
                break;
            }
            if (!registeredVoters.contains(voterId)) {
                System.out.println("Rejected name or id not found on the registered list");
                continue;
            }
            if (votedVoters.contains(voterId)) {
                System.out.println("Rejected: " + voterId + "has already voted. access denied: ");
                continue;
            }

            System.out.println("Enter candidate choice: ");
            String choice = scanner.nextLine();

            String lastHash = blockChain.isEmpty() ?"0":blockChain.get(blockChain.size() - 1).getCurrentHash();


            VoteBlock newVote = new VoteBlock(choice, voterId, lastHash);
            blockChain.add(newVote);
            votedVoters.add(voterId);
            System.out.println("vote secured for. " + voterId + "thank you.");
        }


        System.out.println("polls closed.verifying ledger");
        VotingSystem vs = new VotingSystem();
        vs.blockChain = blockChain;


        String validationResult = vs.validateResults();
        if (validationResult.equals("Results verified.")) {
            System.out.println("verified: final results");
            displayTally(blockChain);
        } else {
            System.out.println("error! Ledger was modified");
        }
        scanner.close();
    }


    // FIX 19: added displayTally method that was called but never defined
    public static void displayTally(List<VoteBlock> blockChain) {
        Map<String, Integer> tally = new HashMap<>();
        for (VoteBlock block : blockChain) {
            tally.put(block.getCandidate(), tally.getOrDefault(block.getCandidate(), 0) + 1);
        }
        System.out.println("--- Vote Tally ---");
        for (Map.Entry<String, Integer> entry : tally.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " vote(s)");
        }
    }
}
