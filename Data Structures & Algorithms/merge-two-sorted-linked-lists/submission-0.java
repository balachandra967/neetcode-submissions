class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode temp1 = list1;
        ListNode temp2 = list2;

        ListNode dummy = new ListNode();
        ListNode newnode = dummy;

        while(temp1 != null && temp2 != null) {

            if(temp1.val < temp2.val) {
                newnode.next = temp1;
                temp1 = temp1.next;
            } else {
                newnode.next = temp2;
                temp2 = temp2.next;
            }

            newnode = newnode.next;
        }

        if(temp1 != null) {
            newnode.next = temp1;
        }

        if(temp2 != null) {
            newnode.next = temp2;
        }

        return dummy.next;
    }
}