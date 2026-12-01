/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null)
        {
            return null;
        }
        HashMap<Node,Node> map = new HashMap<>();
        Node curr= head;
        //  har node ki cpoy 
        while(curr!= null){
            map.put(curr, new Node(curr.val));
            curr= curr.next;

        }
        // connect random point and next pointer
        curr = head;
        while(curr!= null){
        Node copy = map.get(curr);
        // set next pointer 
        copy.next = map.get(curr.next);
        copy.random = map.get(curr.random);
        curr =  curr.next;
        }
        return map.get(head);
    }
}