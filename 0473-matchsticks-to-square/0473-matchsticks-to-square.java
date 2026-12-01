import java.util.*;

class Solution {

    public boolean makesquare(int[] matchsticks) {

        int sum = 0;

        for (int x : matchsticks) {
            sum += x;
        }

        if (sum % 4 != 0) return false;

        int target = sum / 4;

        Arrays.sort(matchsticks);

        // Largest matchstick first
        reverse(matchsticks);

        if (matchsticks[0] > target) return false;

        int[] sides = new int[4];

        return solve(matchsticks, 0, sides, target);
    }

    private boolean solve(int[] arr, int index,
                          int[] sides, int target) {

        if (index == arr.length) {
            return true;
        }

        int current = arr[index];

        for (int i = 0; i < 4; i++) {

            if (sides[i] + current <= target) {

                sides[i] += current;

                if (solve(arr, index + 1, sides, target)) {
                    return true;
                }

                // Backtracking
                sides[i] -= current;
            }

            // Avoid symmetric states
            if (sides[i] == 0) break;
        }

        return false;
    }

    private void reverse(int[] arr) {
        int l = 0, r = arr.length - 1;

        while (l < r) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}