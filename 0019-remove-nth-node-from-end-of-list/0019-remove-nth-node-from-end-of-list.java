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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = dummy;
        int c= count(head);
        for(int i=1; i<c-n;i++){
            curr=curr.next;
        }
        curr.next = curr.next.next;
        return dummy.next;

    }
    public int count(ListNode head){
        int c=1;
        while(head!=null){
            c++;
            head= head.next;
        }return c;
    }
}