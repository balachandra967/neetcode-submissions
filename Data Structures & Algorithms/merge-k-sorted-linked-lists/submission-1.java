class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        int n = lists.length;

        if (n == 0) return null;

        for (int interval = 1; interval < n; interval *= 2) {

            for (int i = 0; i + interval < n; i += interval * 2) {

                lists[i] = insert(lists[i], lists[i + interval]);
            }
        }

        return lists[0];
    }

    public ListNode insert(ListNode node, ListNode n) {

        ListNode d = new ListNode(0);
        ListNode newnode = d;

        while (node != null && n != null) {

            if (node.val <= n.val) {

                newnode.next = node;
                newnode = newnode.next;
                node = node.next;

            } else {

                newnode.next = n;
                newnode = newnode.next;
                n = n.next;
            }
        }

        if (node != null) {
            newnode.next = node;
        }

        if (n != null) {
            newnode.next = n;
        }

        return d.next;
    }
}