
import java.util.*;

class Solution {
    public int minSelection(int[][] availableIntervals, int[][] targetIntervals) {
        Arrays.sort(availableIntervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        Arrays.sort(targetIntervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        // Merge overlapping target intervals
        List<int[]> targets = new ArrayList<>();

        for (int[] t : targetIntervals) {
            if (targets.isEmpty() ||
                t[0] > targets.get(targets.size() - 1)[1]) {
                targets.add(new int[]{t[0], t[1]});
            } else {
                int[] last = targets.get(targets.size() - 1);
                last[1] = Math.max(last[1], t[1]);
            }
        }

        // Max-heap: interval with the farthest endpoint first
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[1], a[1])
        );

        int i = 0;
        int count = 0;
        int coveredUntil = Integer.MIN_VALUE;

        for (int[] target : targets) {
            int left = target[0];
            int right = target[1];

            if (coveredUntil >= right) {
                continue;
            }

            int x = Math.max(left, coveredUntil);

            while (true) {
                while (i < availableIntervals.length &&
                       availableIntervals[i][0] <= x) {
                    pq.offer(availableIntervals[i]);
                    i++;
                }

                while (!pq.isEmpty() && pq.peek()[1] < x) {
                    pq.poll();
                }

                if (pq.isEmpty()) {
                    return -1;
                }

                int[] best = pq.poll();
                int end = best[1];

                if (end < x) {
                    return -1;
                }

                count++;
                coveredUntil = end;

                if (coveredUntil >= right) {
                    break;
                }

                if (coveredUntil <= x) {
                    return -1;
                }

                x = coveredUntil;
            }
        }

        return count;
    }
}
