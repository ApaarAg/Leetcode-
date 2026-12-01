
import java.util.*;

class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {

        int n = deck.length;

        // Sort cards in increasing order
        Arrays.sort(deck);

        // Queue stores positions in the result array
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            queue.offer(i);
        }

        int[] result = new int[n];

        for (int card : deck) {

            // Reveal position: place the smallest remaining card
            int index = queue.poll();
            result[index] = card;

            // Move the next position to the bottom
            if (!queue.isEmpty()) {
                queue.offer(queue.poll());
            }
        }

        return result;
    }
}
