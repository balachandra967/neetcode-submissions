class MinStack {
    int[] st;
    int top;
    int size;

    public MinStack() {
        st= new int[300001];
         top=1;
         size=0;
        
    }
    
    public void push(int val) {
        st[top]=val;
        size++;
        top=top+1;
        
    }
    
    public void pop() {
        top=top-1;
        size--;
        
    }
    
    public int top() {
        return st[top-1];
        
    }
    
    public int getMin() {
        int min=st[1];
        for(int i=1;i<size+1;i++){
            min=Math.min(min,st[i]);
        }
return min;
        
    }
}
