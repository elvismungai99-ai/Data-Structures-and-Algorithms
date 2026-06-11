import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4, 5, 5};

        System.out.println("Original array: " + Arrays.toString(nums));

        int k = removeDuplicates(nums);

        System.out.println("nums.length = " + nums.length);
        System.out.println("k = " + k);
        System.out.println("Array after removal: " + Arrays.toString(Arrays.copyOfRange(nums, 0, k)));
    }

    public static int removeDuplicates (int[] nums) {
        if (nums.length == 0) return 0;
        int slow = 0;

        for (int fast =0; fast<nums.length; fast++){
            if (nums[fast] != nums[slow]){
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow + 1;
    }
}
