class Solution {
    public int carFleet(int target, int[] po, int[] speed) {
        int n=po.length;
        double[] time=new double[n];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(po[i],speed[i]);

        }
        Arrays.sort(po);
        for(int i=0;i<n;i++){
            time[i]= (double) (target-po[i])/map.get(po[i]);
        }
        Stack<Double> st = new Stack<>();
        int count=0;
        for(int i=n-1;i>=0;i--){
            if(st.isEmpty()||st.peek()<time[i]){
                st.push(time[i]);
                
            }
        
        }
        return st.size();
        
    }
}
