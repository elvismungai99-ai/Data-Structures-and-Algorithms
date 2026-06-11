import java.util.*;


public class MoveZeros {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12, 4, 5, 0, 2};
        System.out.println("Original array: " + Arrays.toString(nums));

        MoveZeros sol = new MoveZeros();
        sol.moveZeros(nums);

        System.out.println("zeros moved:" + Arrays.toString(nums));

    }

    public void moveZeros(int[] nums) {
        int write = 0;
        for (int read = 0; read< nums.length; read ++){
            if (nums[read] !=0) {
                nums[write++] = nums[read];
            }
        }

        while (write<nums.length) {
            nums[write++] =0;
        }
    }
}
