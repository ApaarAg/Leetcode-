import java.util.*;
class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;
        // min heap: ye sort krega by soldier count move krega row index
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) ->{
            if(a[0] != b[0]){
                return a[0]-b[0];
            }
            return a[1] - b[1];
        });

        // ab hm count krenge soldires ko har row mei
        for(int i = 0; i < m;i++){
            int soldiers = 0;
            for(int j = 0; j < n;j++){
                if(mat[i][j] == 1){
                    soldiers++;
            }else{
                break; // agar mereko soldiers appear krete hai civilans se pehle
            }

        }
        // store krenge soldier ka count, row index
        pq.offer(new int[]{soldiers,i});
    }
    // ab hm nikalenge k weakest row
    int [] result = new int[k];
    for(int i = 0; i<k;i++){
        result[i] = pq.poll()[1];
    }
    return result;
}
}
