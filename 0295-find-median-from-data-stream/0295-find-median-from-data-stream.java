
import java.util.*;

class MedianFinder {

    // Max-heap: stores the smaller half
    private PriorityQueue<Integer> small =
        new PriorityQueue<>((a, b) -> Integer.compare(b, a));

    // Min-heap: stores the larger half
    private PriorityQueue<Integer> large =
        new PriorityQueue<>();

    public MedianFinder() {
    }

    public void addNum(int num) {

        // Step 1: Add to the max-heap
        small.offer(num);

        // Step 2: Ensure every element in large >= every element in small
        large.offer(small.poll());

        // Step 3: Balance heap sizes
        if (small.size() < large.size()) {
            small.offer(large.poll());
        }
    }

    public double findMedian() {

        // Odd number of elements
        if (small.size() > large.size()) {
            return small.peek();
        }

        // Even number of elements
        return ((double) small.peek() + large.peek()) / 2.0;
    }
}
