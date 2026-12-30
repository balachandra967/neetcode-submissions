

class LFUCache {
    int capacity;
    HashMap<Integer, Node> map;
    HashMap<Integer, Linked> freqmap;
    int size;
    int minfreq;

    class Node {
        Node prev;
        Node next;
        int val;
        int key;
        int freq;

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            prev = null;
            next = null;
            freq = 1;
        }
    }

    class Linked {
        Node head;
        Node tail;
        int size;

        public Linked() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;

            size = 0;
        }

        public void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        public void insert(Node node) {
            node.next = head.next;
            head.next.prev = node;
            head.next = node;
            node.prev = head;
            size++;
        }
    }

    public LFUCache(int capacity) {
        this.capacity = capacity;
        freqmap = new HashMap<>();
        map = new HashMap<>();
        size = 0;
        minfreq = 0;
    }

    public void updatefreq(Node node) {
        int oldfreq = node.freq;

        Linked list = freqmap.get(oldfreq);

        list.remove(node);

        if (list.size == 0) {
            freqmap.remove(oldfreq);

            if (minfreq == oldfreq) {
                minfreq++;
            }
        }

        node.freq++;

        if (!freqmap.containsKey(node.freq)) {
            freqmap.put(node.freq, new Linked());
        }

        freqmap.get(node.freq).insert(node);
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        updatefreq(node);

        return node.val;
    }

    public void put(int key, int value) {

        if (capacity == 0) return;

        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.val = value;

            updatefreq(node);

            return;
        }

        if (size == capacity) {

            Linked list = freqmap.get(minfreq);

            Node node = list.tail.prev;

            list.remove(node);

            map.remove(node.key);

            size--;

            if (list.size == 0) {
                freqmap.remove(minfreq);
            }
        }

        Node node = new Node(key, value);

        map.put(key, node);

        minfreq = 1;

        if (!freqmap.containsKey(1)) {
            freqmap.put(1, new Linked());
        }

        freqmap.get(1).insert(node);

        size++;
    }
}