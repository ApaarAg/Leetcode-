
import java.util.*;

class Solution {

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;

        // Start or destination is blocked
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
            return -1;
        }

        // Eight possible directions
        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},            {0, 1},
            {1, -1},  {1, 0},   {1, 1}
        };

        Queue<int[]> queue = new LinkedList<>();

        // Store row, column, and path length
        queue.offer(new int[]{0, 0, 1});

        // Mark the start as visited
        grid[0][0] = 1;

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int r = current[0];
            int c = current[1];
            int distance = current[2];

            // Destination reached
            if (r == n - 1 && c == n - 1) {
                return distance;
            }

            for (int[] dir : directions) {

                int nr = r + dir[0];
                int nc = c + dir[1];

                // Check bounds and whether the cell is open
                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < n &&
                    grid[nr][nc] == 0) {

                    // Mark visited when adding to queue
                    grid[nr][nc] = 1;

                    queue.offer(new int[]{
                        nr, nc, distance + 1
                    });
                }
            }
        }

        return -1;
    }
}
