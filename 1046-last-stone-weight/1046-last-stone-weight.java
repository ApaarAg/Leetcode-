class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxheap= new PriorityQueue<>(Collections.reverseOrder());
        for(int s:stones){
            maxheap.offer(s);
        }
        while(maxheap.size()>1){
            int f= maxheap.poll();
            int s= maxheap.poll();
            if(f!=s) maxheap.offer(f-s);
        }
        return maxheap.isEmpty() ? 0: maxheap.peek();
    }
}