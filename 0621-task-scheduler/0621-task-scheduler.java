
import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        // Step 1: Count task frequencies
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Step 2: Max-heap based on remaining frequency
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b, a)
        );

        for (int f : freq) {
            if (f > 0) {
                pq.offer(f);
            }
        }

        int time = 0;

        // Step 3: Process tasks in cycles of n + 1
        while (!pq.isEmpty()) {
            List<Integer> remaining = new ArrayList<>();
            int cycle = n + 1;

            for (int i = 0; i < cycle; i++) {
                if (!pq.isEmpty()) {
                    int count = pq.poll();
                    count--;

                    if (count > 0) {
                        remaining.add(count);
                    }

                    time++;
                } else if (!remaining.isEmpty()) {
                    // Idle time is needed while tasks are cooling down
                    time++;
                }
            }

            // Add unfinished tasks back to the heap
            pq.addAll(remaining);
        }

        return time;
    }
}
