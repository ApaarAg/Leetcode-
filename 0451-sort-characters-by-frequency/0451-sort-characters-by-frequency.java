
import java.util.*;

class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> freq = new HashMap<>();

        // Step 1: Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Max-heap based on frequency
        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(freq.get(b), freq.get(a))
        );

        pq.addAll(freq.keySet());

        // Step 3: Build result in decreasing frequency order
        StringBuilder result = new StringBuilder();

        while (!pq.isEmpty()) {
            char ch = pq.poll();

            int count = freq.get(ch);

            for (int i = 0; i < count; i++) {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
