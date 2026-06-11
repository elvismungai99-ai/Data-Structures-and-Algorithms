package com.elvis.java.learning.projects;

import java.util.HashMap;
import java.util.Map;
public class LongestValidSubarray {

    public static class Result {
        int length;
        int start;
        int end;

        public Result(int length, int start, int end) {
            this.length = length;
            this.start = start;
            this.end = end;


        }
    }

    public static Result LongestValidSubArray(int[] nums , int k) {
        int left = 0;
        int oddCount = 0;
        int sum = 0;
        Map<Integer, Integer> freqMap = new HashMap<>();
        Result maxResult = new Result(0, -1, -1);

        for (int right = 0; right < nums.length; right++) {
            sum = sum + nums[right];

            //frequency tracking number of times a number is appearing

            freqMap.put(nums[right], freqMap.getOrDefault(nums[right], 0) + 1);

            //checks if the new number is odd, cannot be divided by 2 and if remainder is not 0 it is an odd number
            if (nums[right] % 2 != 0) {
                oddCount++;
            }

            //shrinking the window

            while (oddCount > k || freqMap.get(nums[right]) > 2 || sum % 3 == 0) {
                freqMap.put(nums[left], freqMap.get(nums[left]) - 1);
                if (freqMap.get(nums[left]) == 0) {
                    freqMap.remove(nums[left]);
                }
                if (nums[left] % 2 != 0) {
                    oddCount--;
                }
                sum = sum - nums[left];
                left++;
            }
            if (right - left + 1 > maxResult.length) {
                maxResult = new Result(right - left + 1, left, right);
            }
        }
        return maxResult;
    }
    public static void main(String[] args){
        int[]nums={1,2,3,4,5,6};
                int k=3;


        Result result= LongestValidSubArray(nums,k);
        System.out.println("length: "+ result.length+ "start: "+ result.start+ "end: "+result.end);
    }

}

