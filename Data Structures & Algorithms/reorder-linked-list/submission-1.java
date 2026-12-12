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
    public void reorderList(ListNode head) {
        //intial node stays the same
        //n = length of list  
        //alternates between 0, n-1, 1, n-2

        // 0 --> 1 --> n
        // hashMap 

        if(head.next == null){
            return;
        }

        Map<Integer, ListNode> listOrder = new HashMap<>();
        int position = 0, n = 0;
        ListNode curr = head;
        
        while(curr != null){
            listOrder.put(position, curr);
            position++;
            n++;
            curr = curr.next;
        }

        curr = head;
        position = 1;

        for(int i = 1; i <= n/2; i++){
            ListNode temp = curr.next;
            curr.next = listOrder.get(n-i);
            curr.next.next = temp;
            curr = temp;
        }
        curr.next = null;

        return;

    }
}
