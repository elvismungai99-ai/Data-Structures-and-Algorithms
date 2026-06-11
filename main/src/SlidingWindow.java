import java.util.*;

public class SlidingWindow {
    public static void main(String[] args) {
        int[] arr = {10, 30, 21, 13, 15, 23, 16, 17};
        int k = 3;

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Window size: " + k);

        if (k > arr.length) {
            System.out.println("Window size cannot be larger than the number of elements.");
            return;
        }

        int result = maxSubArray(arr, k);
        System.out.println("Max window sum: " + result);

    }

    public static int maxSubArray(int[] nums, int k) {
        int n =  nums.length;

        if (n<k) return -1;
        int windowSum = 0;

        for (int i =0; i<n; i++) {
            windowSum += nums[i];
        }
        int maxSum = windowSum;

        for (int right = k; right < n; right++) {
            windowSum += nums[right]-nums[right-k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}
