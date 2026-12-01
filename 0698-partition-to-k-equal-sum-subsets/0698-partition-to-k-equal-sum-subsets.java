import java.util.*;

class Solution {

    public boolean canPartitionKSubsets(int[] nums, int k) {

        if (nums.length < k) return false;

        int sum = 0;

        for (int x : nums) {
            sum += x;
        }

        if (sum % k != 0) return false;

        int target = sum / k;

        Arrays.sort(nums);

        // Reverse to descending order
        for (int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - 1 - i];
            nums[nums.length - 1 - i] = temp;
        }

        if (nums[0] > target) return false;

        int[] subsets = new int[k];

        return solve(nums, 0, subsets, target);
    }

    private boolean solve(int[] nums, int index,
                          int[] subsets, int target) {

        if (index == nums.length) {
            return true;
        }

        int current = nums[index];

        for (int i = 0; i < subsets.length; i++) {

            if (subsets[i] + current <= target) {

                subsets[i] += current;

                if (solve(nums, index + 1, subsets, target)) {
                    return true;
                }

                // Backtracking
                subsets[i] -= current;
            }

            // Symmetry pruning
            if (subsets[i] == 0) break;
        }

        return false;
    }
}