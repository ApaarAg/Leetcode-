
import java.util.*;

class Solution {

    public int openLock(String[] deadends, String target) {

        Set<String> dead = new HashSet<>(Arrays.asList(deadends));

        // Starting state is blocked
        if (dead.contains("0000")) {
            return -1;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer("0000");
        visited.add("0000");

        int moves = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            // Process all states reachable in this number of moves
            for (int i = 0; i < size; i++) {

                String current = queue.poll();

                // Target reached
                if (current.equals(target)) {
                    return moves;
                }

                // Try turning each of the four wheels
                for (int j = 0; j < 4; j++) {

                    char[] digits = current.toCharArray();

                    // Turn wheel forward
                    digits[j] = (char) (
                        '0' + (digits[j] - '0' + 1) % 10
                    );

                    String up = new String(digits);

                    if (!dead.contains(up) && visited.add(up)) {
                        queue.offer(up);
                    }

                    // Turn wheel backward
                    digits = current.toCharArray();

                    digits[j] = (char) (
                        '0' + (digits[j] - '0' + 9) % 10
                    );

                    String down = new String(digits);

                    if (!dead.contains(down) && visited.add(down)) {
                        queue.offer(down);
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}
