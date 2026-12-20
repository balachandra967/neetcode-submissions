class Solution {
    public int[] asteroidCollision(int[] as) {
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<as.length;i++){
            int num=as[i];
            
            while(!st.isEmpty()&&st.peek()>0&&num<0){
                int a=st.pop();
                if(a==-num){
                    num=0;
                    continue;
                }else{
                    if(a>-num){
                        num=0;
                        st.push(a);
                    }else{
                        continue;
                        
                    }
                }
            }
            if(num==0)
                continue;
            
            st.push(num);
            
        }
        int[] res = new int[st.size()];
        for(int i=0;i<st.size();i++){
            res[i]=st.get(i);
        }
        return res;
        
    }
}