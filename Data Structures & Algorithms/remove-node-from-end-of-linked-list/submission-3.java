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
        // two pass 
        int totalLength = 0, nodeToRemove = 0, place = 0;
        ListNode temp = head;
        while(temp != null){
            totalLength++;
            temp = temp.next;
        }

        nodeToRemove = totalLength - n;
        if(nodeToRemove == 0){
            return head.next;
        }

        temp = head;
        while(temp.next != null){
            if((place + 1) == nodeToRemove){
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
            place++;
        }

        return head;


    }
}
