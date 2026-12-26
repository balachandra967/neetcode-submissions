class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode temp = l1;
        ListNode temp2 = l2;

        int r = 0;

        ListNode d = new ListNode(0);
        ListNode newnode = d;

        while(temp != null && temp2 != null) {

            int res = temp.val + temp2.val + r;

            r = res / 10;

            ListNode node = new ListNode(res % 10);

            newnode.next = node;
            newnode = newnode.next;

            temp = temp.next;
            temp2 = temp2.next;
        }

        while(temp != null) {

            int res = temp.val + r;

            r = res / 10;

            ListNode node = new ListNode(res % 10);

            newnode.next = node;
            newnode = newnode.next;

            temp = temp.next;
        }

        while(temp2 != null) {

            int res = temp2.val + r;

            r = res / 10;

            ListNode node = new ListNode(res % 10);

            newnode.next = node;
            newnode = newnode.next;

            temp2 = temp2.next;
        }

        if(r != 0) {
            newnode.next = new ListNode(r);
        }

        return d.next;
    }
}