import java.util.*;

class Solution {

    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        // 0 = Unvisited
        // 1 = Currently visiting
        // 2 = Safe
        // 3 = Unsafe

        int[] state = new int[n];

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (dfs(i, graph, state)) {
                ans.add(i);
            }
        }

        return ans;
    }

    public boolean dfs(int node, int[][] graph, int[] state) {

        // Already processed
        if (state[node] == 2) return true;
        if (state[node] == 3) return false;

        // Cycle detected
        if (state[node] == 1) return false;

        state[node] = 1;

        for (int neighbor : graph[node]) {

            if (!dfs(neighbor, graph, state)) {
                state[node] = 3;
                return false;
            }
        }

        // All neighbors are safe
        state[node] = 2;

        return true;
    }
}