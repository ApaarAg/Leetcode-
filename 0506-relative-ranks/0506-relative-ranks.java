import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(score[b], score[a])
        );

        for (int i = 0; i < n; i++) pq.offer(i);

        String[] ans = new String[n];
        int rank = 1;

        while (!pq.isEmpty()) {
            int i = pq.poll();

            if (rank == 1) ans[i] = "Gold Medal";
            else if (rank == 2) ans[i] = "Silver Medal";
            else if (rank == 3) ans[i] = "Bronze Medal";
            else ans[i] = String.valueOf(rank);

            rank++;
        }

        return ans;
    }
}