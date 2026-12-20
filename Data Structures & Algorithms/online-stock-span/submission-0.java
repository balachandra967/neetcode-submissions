class StockSpanner {
    Stack<Integer> st;
    int count;
    int[] arr;

    public StockSpanner() {
        st= new Stack<>();
        count=0;
        arr=new int[1000001];
        
    }
    
    public int next(int price) {
        arr[count]=price;
        while(!st.isEmpty()&&arr[st.peek()]<=price){
            st.pop();
        }
        int span;
        
        if(st.isEmpty()){
              span=count+1;
        }else{
span= count-st.peek();
        }
        st.push(count);
        count++;
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */