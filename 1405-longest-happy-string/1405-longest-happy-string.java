import java.util.*;
class Solution {
    public String longestDiverseString(int a, int b, int c) {
        StringBuilder sb = new StringBuilder();

        // storage
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x,y) -> y[1] - x[1]
        );
        if(a > 0) pq.offer(new int []{'a', a});
        if(b > 0) pq.offer(new int []{'b', b});
        if(c > 0) pq.offer(new int []{'c', c});

        while(!pq.isEmpty()){
            // first character with highest count will be printed
            int[] first = pq.poll();
            int n = sb.length();

            if( n >= 2 && 
            sb.charAt(n-1) == first[0] && 
            sb.charAt(n-2) == first[0]){
                if(pq.isEmpty()){
                    break;
                }

                int [] second = pq.poll();
                sb.append((char) second[0]);
                second[1]--;

                // add krenge agR CHARACTER ALREADU HAI TO
                if(second[1] > 0){
                    pq.offer(second);
                }
                pq.offer(first);

            }else{
                sb.append((char) first[0]);
                first[1]--;

                if(first[1] > 0){
                    pq.offer(first);
                }
            }
        }
        return sb.toString();
    }
}