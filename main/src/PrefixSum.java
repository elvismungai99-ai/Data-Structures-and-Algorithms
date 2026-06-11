import java.util.*;

public class PrefixSum {

    public static int[] buildPrefix(int[] arr) {
        int[] prefix = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        return prefix;
    }

    public static int rangeSum(int[] prefix, int l, int r) {
        return prefix[r + 1] - prefix[l];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Prefix Sum Calculator ");
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = scanner.nextInt();
        }

        int[] prefix = buildPrefix(arr);

        System.out.println("Original array: " + Arrays.toString(arr));
        System.out.println("Prefix sum array: " + Arrays.toString(prefix));

        System.out.println(" Verification of Prefix Sum");
        int runningSum = 0;
        for (int i = 0; i < n; i++) {
            runningSum += arr[i];
            System.out.println("prefix[" + (i+1) + "] should be " + runningSum +
                    " Actual: " + prefix[i+1] + " ");
        }

        System.out.println("  Test Range Sum Queries   ");
        while (true) {
            System.out.print("Enter left index (l) or -1 to quit: ");
            int l = scanner.nextInt();

            if (l == -1) {
                break;
            }

            System.out.print("Enter right index (r): ");
            int r = scanner.nextInt();

            if (l < 0 || r >= n || l > r) {
                System.out.println("Invalid indices! l must be between 0 and " + (n-1) +
                        ", r between 0 and " + (n-1) + ", and l <= r");
                continue;
            }

            int sum = rangeSum(prefix, l, r);

            int manualSum = 0;
            for (int i = l; i <= r; i++) {
                manualSum += arr[i];
            }

            System.out.println("Sum from index " + l + " to " + r + ": " + sum);
            System.out.println("Manual verification: " + manualSum);
            System.out.println(" Correct!" + (sum == manualSum ? "" : " ERROR!"));
        }

        scanner.close();
        System.out.println("Program ended.");
    }
}