class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq= new PriorityQueue<>((a,b)-> Integer.compare(distance(b),distance(a)));
        for(int[] p : points) {
            pq.offer(p);
            if(pq.size()>k){
                pq.poll();
            }
        }
        int[][] res= new int[k][2];
        for(int i=0;i<k;i++){
            res[i]= pq.poll();
        }
        return res;
    }
    private int distance(int[]point){
        return (point[0]*point[0] 
        +point[1]*point[1]);
    }
}