package com.ia;

public class GroupSum {

    public static boolean groupSum(int start, int[] nums, int target) {
        // base: if finish array,checking if target reach
        if (start >= nums.length) {
            return target == 0;
        }

        int current = nums[start];

        //  If the number is a multiple of 5, we MUST include it
        if (current % 5 == 0) {
            // If the next number is 1, it must NOT be chosen
            if (start + 1 < nums.length && nums[start + 1] == 1) {
                return groupSum(start + 2, nums, target - current);
            }
            return groupSum(start + 1, nums, target - current);
        }

        // If previous number was a multiple of 5 and current is 1,
        // this 1 is not allowed to be chosen
        if (current == 1 && start > 0 && nums[start - 1] % 5 == 0) {
            return groupSum(start + 1, nums, target);
        }

        // Otherwise, try both possibilities:
        // 1) take current number
        // 2) skip current number
        if (groupSum(start + 1, nums, target - current)) {
            return true;
        }
        return groupSum(start + 1, nums, target);
    }

    public static void main(String[] args) {
        System.out.println(groupSum(0, new int[]{2, 5, 10, 4}, 19)); // true
        System.out.println(groupSum(0, new int[]{2, 5, 10, 4}, 17)); // true
        System.out.println(groupSum(0, new int[]{2, 5, 10, 4}, 12)); // false
    }
}
