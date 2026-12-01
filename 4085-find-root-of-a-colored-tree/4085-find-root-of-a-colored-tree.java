
class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        int n = colors.length();

        int[] indegree = new int[n];
        int[] outdegree = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            char a = colors.charAt(u);
            char b = colors.charAt(v);

            if (a == b) {
                return -1;
            }

            if (next(a) == b) {
                outdegree[u]++;
                indegree[v]++;
            } else {
                outdegree[v]++;
                indegree[u]++;
            }
        }

        int root = -1;

        for (int i = 0; i < n; i++) {
            if (outdegree[i] > 2 || indegree[i] > 1) {
                return -1;
            }

            if (indegree[i] == 0) {
                if (root != -1) {
                    return -1;
                }
                root = i;
            }
        }

        return root;
    }

    private char next(char c) {
        if (c == 'R') return 'B';
        if (c == 'B') return 'W';
        return 'R';
    }
}
