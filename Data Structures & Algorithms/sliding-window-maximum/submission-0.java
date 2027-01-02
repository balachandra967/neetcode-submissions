class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> q= new ArrayDeque<>();
        int[] res=new int[nums.length-k+1];
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(!q.isEmpty()&&q.peekFirst()<=i-k){
                q.removeFirst();
            }
            while(!q.isEmpty()&&nums[q.peekLast()]<nums[i]){
                q.removeLast();
            }
              q.addLast(i);
            if(i>=k-1){
                res[i-k+1]=nums[q.peekFirst()];

            }
          

        }
        return res;
        
    }
}
