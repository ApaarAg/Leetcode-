class Solution {
    public int maxProduct(int[] nums) {
        PriorityQueue<Integer> pq= new PriorityQueue<>(Collections.reverseOrder());
        for(int n:nums) pq.offer(n);
        int f= pq.poll()-1;
        int s= pq.poll()-1;
        return f*s;
    }
}