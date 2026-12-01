import java.util.*;
class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        // min heap bnaiege jo {elevetion,row, column}
        PriorityQueue<int[] >pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0], b[0])

        );
        // hm track krenge total visited cells
        boolean[][] visited = new boolean [n][n];
        // start krna top left se
        pq.offer(new int[]{grid[0][0],0,0});
        visited[0][0] = true;
        // directions- left, right,up, down
        int[][] directions = {
            {0,-1},{0,1},{-1,0},{1,0}
        };
        while(!pq.isEmpty()) {
            // smallest elevation vale cell ko return krenge
            int [] current = pq.poll();
            int elevation = current[0];
            int row = current[1];
            int col = current[2];

            // destination reached
            if(row == n-1 && col == n-1){
                return elevation;
            }

            // sare directions mei move krenge
            for(int [] dir: directions){
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                // check krfenge boundaries and visting staus
                if(newRow >= 0 && newRow < n &&
                newCol >= 0 && newCol < n && !visited[newRow][newCol]){
                    visited[newRow][newCol] = true;

                    int newElevation = Math.max(elevation,grid[newRow][newCol]
                    );
                    pq.offer(new int[]{
                        newElevation, newRow,newCol
                    });
                }
            }
        }
        return -1;
        
    }
}