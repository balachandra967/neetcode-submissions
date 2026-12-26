/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node> map = new HashMap<>();

        Node d= new Node(0);
        Node newnode=d;
        Node temp=head;
        while(temp!=null){
            Node node = new Node(temp.val);
        map.put(temp,node);
            newnode.next=node;
            newnode=newnode.next;
            temp=temp.next;
        }
        temp=head;
        newnode=d.next;
         while(temp!=null){
            newnode.random=map.get(temp.random);
            newnode=newnode.next;
            temp=temp.next;
        }
        return d.next;
        
    }
}
