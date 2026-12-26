class MyCircularQueue {
    class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }
    int k;
    int size;
    ListNode front;
    ListNode rear;
    public MyCircularQueue(int k) {
        this.k = k;
        size = 0;
        front = null;
        rear = null;
    }
    public boolean enQueue(int value) {
        if(size == k) return false;
        ListNode node = new ListNode(value);
if(size == 0) {
            front = node;
            rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        rear.next = front;
        size++;
        return true;
    }
    public boolean deQueue() {
        if(size == 0) return false;

        if(size == 1) {
            front = null;
            rear = null;
        } else {
            front = front.next;
            rear.next = front;
        }
        size--;

        return true;
    }

    public int Front() {
        if(size == 0) return -1;
        return front.val;
    }

    public int Rear() {
        if(size == 0) return -1;
        return rear.val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == k;
    }
}