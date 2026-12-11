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
        //create head of new List 

        Map<Node,Node>oldNodes = new HashMap<>();
        oldNodes.put(null,null);
        Node curr = head;
        while(curr != null){
            Node copy = new Node(curr.val);
            oldNodes.put(curr, copy);
            curr = curr.next;
        }
        curr = head;

        while(curr != null){
            Node copy = oldNodes.get(curr);
            copy.next = oldNodes.get(curr.next);
            copy.random = oldNodes.get(curr.random);
            curr = curr.next;
        }

        return oldNodes.get(head);
    }
}
