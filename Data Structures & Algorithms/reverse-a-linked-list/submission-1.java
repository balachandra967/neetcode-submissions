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
    public ListNode reverseList(ListNode head) {
        ListNode temp=head;
        ListNode prev=null;
        ListNode cuurent=head;
    
        while(cuurent!=null){
         temp=cuurent.next;
         cuurent.next=prev;
         prev=cuurent;
         cuurent=temp;
         
        }
        return prev;
        
    }
}
