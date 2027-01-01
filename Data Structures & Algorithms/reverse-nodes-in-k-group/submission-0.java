class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        int size = 0;

        while(temp != null){
            size++;
            temp = temp.next;
        }

        temp = head;

        int n = size / k;

        if(n == 0) return head;

        ListNode[] arrnode = new ListNode[2 * n];

        for(int i = 0; i < n; i++){

            int j = 0;

            ListNode prev = null;
            ListNode cuur = temp;

            // Store the tail of the reversed group
            arrnode[i * 2] = temp;

            while(j < k){

                ListNode next = cuur.next;

                cuur.next = prev;

                prev = cuur;

                cuur = next;

                j++;
            }

            // Store the head of the reversed group
            arrnode[i * 2 + 1] = prev;

            // Move to the next group
            temp = cuur;
        }

        // Connect all reversed groups
        for(int i = 0; i < n - 1; i++){

            arrnode[i * 2].next =
                arrnode[i * 2 + 3];
        }

        // Connect remaining unreversed nodes
        arrnode[n * 2 - 2].next = temp;

        return arrnode[1];
    }
}