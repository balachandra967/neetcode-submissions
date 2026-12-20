class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int area=0;
        int max=0;
        int hg=0;
        int width=0;
        for(int i=0;i<=heights.length;i++){
            if(i==heights.length){
                hg=0;
            }else{
                hg=heights[i];
            }
            while(!st.isEmpty()&&heights[st.peek()]>hg){
               int h= heights[st.pop()];
                
                if(st.isEmpty()){
                 width=i;
                }else{
                     width=i-st.peek()-1;
                }
                
                area=width*h;
                max=Math.max(area,max);

            }
            st.push(i);
        }
        return max;
    }
}
