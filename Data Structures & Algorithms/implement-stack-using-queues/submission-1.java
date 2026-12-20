class MyStack {
    Deque<Integer> q;
    Deque<Integer> l;

    public MyStack() {
        q=new ArrayDeque<>();
        l=new ArrayDeque<>();
        
    }
    
    public void push(int x) {
        q.addLast(x);
        l.addFirst(x);
        
    }
    
    public int pop() {
    return     l.removeFirst();

        
    }
    
    public int top() {
        return l.peekFirst();
        
    }
    
    public boolean empty() {
        return l.isEmpty();
        
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */