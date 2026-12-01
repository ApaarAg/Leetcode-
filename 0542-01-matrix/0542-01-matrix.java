
import java.util.*;

class Solution {

    public int[][] updateMatrix(int[][] mat) {

        int rows = mat.length;
        int cols = mat[0].length;

        Queue<int[]> queue = new LinkedList<>();

        // Step 1: Add every zero to the queue
        // Mark all ones as unvisited (-1)
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (mat[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                } else {
                    mat[r][c] = -1;
                }
            }
        }

        int[][] directions = {
            {-1, 0}, // up
            {1, 0},  // down
            {0, -1}, // left
            {0, 1}   // right
        };

        // Step 2: BFS from all zeros
        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int r = current[0];
            int c = current[1];

            for (int[] dir : directions) {

                int nr = r + dir[0];
                int nc = c + dir[1];

                // Check boundaries and unvisited cells
                if (nr >= 0 && nr < rows &&
                    nc >= 0 && nc < cols &&
                    mat[nr][nc] == -1) {

                    mat[nr][nc] = mat[r][c] + 1;

                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return mat;
    }
}
