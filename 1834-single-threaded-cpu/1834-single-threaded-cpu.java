
import java.util.*;

class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        // Store: [enqueueTime, processingTime, originalIndex]
        int[][] arr = new int[n][3];

        for (int i = 0; i < n; i++) {
            arr[i][0] = tasks[i][0];
            arr[i][1] = tasks[i][1];
            arr[i][2] = i;
        }

        // Sort tasks by enqueue time
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap: processing time first, then original index
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        int[] result = new int[n];
        int idx = 0;
        int completed = 0;
        long time = 0;

        while (completed < n) {

            // Add all tasks available at the current time
            while (idx < n && arr[idx][0] <= time) {
                pq.offer(arr[idx]);
                idx++;
            }

            if (pq.isEmpty()) {
                // Jump to the next task's enqueue time
                time = arr[idx][0];
                continue;
            }

            // Select the task with the shortest processing time
            int[] task = pq.poll();

            result[completed] = task[2];
            completed++;

            time += task[1];
        }

        return result;
    }
}
