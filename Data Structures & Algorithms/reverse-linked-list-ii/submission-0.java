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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp=head;
          ListNode d = new ListNode(0);
          d.next=head;
          ListNode before=d;
        ListNode cuurent=head;
        ListNode prev=null;
        int i=1;
        while(i<left){
            before=temp;
            temp=temp.next;
            i++;
        }
        ListNode le=temp;
        while(i<right){
            temp=temp.next;
            i++;
        }
        cuurent=le;
        ListNode last=temp.next;
        while(cuurent!=last){
            temp=cuurent.next;
            cuurent.next=prev;
            prev=cuurent;
            cuurent=temp;
            
        }
        before.next=prev;
        le.next=last;
        return d.next;




        
    }
}