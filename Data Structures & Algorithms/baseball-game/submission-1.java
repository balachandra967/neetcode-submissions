class Solution {
    public int calPoints(String[] op) {
        int n=op.length;
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<n;i++){
            if(op[i].equals("+")){
                int a=stack.pop();
                int b=stack.pop();
                stack.push(b);
                stack.push(a);
                stack.push(a+b);
            }else{
                if(op[i].equals("D")){
                    int a=stack.pop();
                    stack.push(a);
                    stack.push(a*2);
                }else if(op[i].equals("C")){
                    stack.pop();
                }else{
                    int a=Integer.parseInt(op[i]);
                    stack.push(a);
                }
            }
        }
        int res=0;
        while(!stack.isEmpty()){
res+=stack.pop();
      }
        return res;
    }
}