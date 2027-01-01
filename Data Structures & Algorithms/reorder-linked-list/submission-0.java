class Solution {
    public void reorderList(ListNode head) {

        if(head == null || head.next == null){
            return;
        }

        ListNode temp = head;
        int size = 0;

        while(temp != null){
            temp = temp.next;
            size++;
        }

        temp = head;
        int i = 0;

        while(i < (size - 1) / 2){
            temp = temp.next;
            i++;
        }

        ListNode prev = null;
        ListNode cuur = temp.next;
        temp.next = null;

        while(cuur != null){
            ListNode next = cuur.next;
            cuur.next = prev;
            prev = cuur;
            cuur = next;
        }

        ListNode temp1 = head;
        temp = prev;

        while(temp != null){
            ListNode prev1 = temp1.next;
            prev = temp.next;

            temp1.next = temp;
            temp.next = prev1;

            temp1 = prev1;
            temp = prev;
        }
    }
}