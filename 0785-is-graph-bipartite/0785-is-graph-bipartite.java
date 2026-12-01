import java.util.*;

class Solution {
    public boolean isBipartite(int[][] graph) {

        int n = graph.length;

        int[] color = new int[n];
        Arrays.fill(color, -1);

        Queue<Integer> queue = new LinkedList<>();

        // Handle disconnected components
        for (int i = 0; i < n; i++) {

            if (color[i] != -1) {
                continue;
            }

            queue.offer(i);
            color[i] = 0;

            while (!queue.isEmpty()) {

                int node = queue.poll();

                for (int neighbor : graph[node]) {

                    // Unvisited neighbor
                    if (color[neighbor] == -1) {

                        color[neighbor] = 1 - color[node];
                        queue.offer(neighbor);

                    } 
                    // Same color on adjacent nodes
                    else if (color[neighbor] == color[node]) {

                        return false;
                    }
                }
            }
        }

        return true;
    }
}