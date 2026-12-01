
class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int r = 0, c = 0;

        boolean[][] visited = new boolean[m][n];
        visited[0][0] = true;

        while (true) {
            char dir = grid[r][c];

            int nr = r;
            int nc = c;

            if (dir == 'L') {
                nc--;
            } else if (dir == 'R') {
                nc++;
            } else if (dir == 'U') {
                nr--;
            } else if (dir == 'D') {
                nr++;
            }

            // Stop if outside the grid
            if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                break;
            }

            // Stop if the next cell was already visited
            if (visited[nr][nc]) {
                break;
            }

            r = nr;
            c = nc;
            visited[r][c] = true;
        }

        return new int[]{r, c};
    }
}
