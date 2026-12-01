class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> queue= new LinkedList<>();
        for(int stud : students){
            queue.offer(stud);
        }
        int i=0;
        int unable=0;
        while(!queue.isEmpty() && unable<queue.size()){
            if(queue.peek()==sandwiches[i]){
                queue.poll();
                i++;
                unable=0;
            }else{
                queue.offer(queue.poll());
                unable++;
            }
        }
        return queue.size();
    }
}