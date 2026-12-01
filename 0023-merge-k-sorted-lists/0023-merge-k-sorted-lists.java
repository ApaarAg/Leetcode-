/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq= new PriorityQueue<>((a,b)-> a.val - b.val);
        ListNode dummy = new ListNode (0);
        ListNode curr= dummy;
        for(ListNode i : lists){
            if(i != null) pq.offer(i);
        }
        while(!pq.isEmpty()){
            ListNode node= pq.poll();
            curr.next= node;
            if(node.next != null) pq.offer(node.next);
            curr= curr.next;
        }
        return dummy.next;

    }
}