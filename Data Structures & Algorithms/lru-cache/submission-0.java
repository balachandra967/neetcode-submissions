class LRUCache {
    class Node{
        Node prev;
        Node next;
        int val;
        int key;
        public Node(int key,int val){
            this.key=key;
this.val=val;
prev=null;
next=null;
        }
    }
    HashMap<Integer,Node> map;
    Node head;
    Node tail;
    int capacity;


    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
        map=new HashMap<>();

        
    }
    public void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    public void insert(Node node){
        node.next=head.next;
        head.next.prev=node;
        head.next=node;
        node.prev=head;
    } 
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node =map.get(key);
        remove(node);
        insert(node);
        return node.val;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node =map.get(key);
        
        
        remove(node);
        node.val=value;
        insert(node);
        }else{
            if(map.size()==capacity){
                Node lru=tail.prev;
                remove(lru);
                map.remove(lru.key);
                Node n=new Node(key,value);
                insert(n);
                map.put(key,n);
            }else{
            Node n=new Node(key,value);
            insert(n);
            map.put(key,n);
        }
        }
    }
        
    }

