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
        int size=0;
        ListNode temp=head;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        int t=size-n;
         if(t == 0) return head.next;
        int i=0;
        temp=head;
        while(i<t-1){
            temp=temp.next;
i++;

        }
        temp.next=temp.next.next;
        
        return head;

    }
}
