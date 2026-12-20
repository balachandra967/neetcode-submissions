class MyQueue {
    Stack<Integer> st;
    Stack<Integer> st1;


    public MyQueue() {
        st=new Stack<>();
        st1=new Stack<>();
        
    }
    
    public void push(int x) {
        st.push(x);
        st1.clear();
        for(int i=st.size()-1;i>=0;i--){
            st1.push(st.get(i));
        }

        
    }
    
    public int pop() {
        
        int a=st1.pop();
        st.clear();
        for(int i=st1.size()-1; i>=0;i--){
            st.push(st1.get(i));
        }
        return a;

        
    }
    
    public int peek() {
        
        return st1.peek();
    }
    
    public boolean empty() {
        return st1.isEmpty();
        
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */