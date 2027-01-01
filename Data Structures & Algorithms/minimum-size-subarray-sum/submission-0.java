class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int left=0;
        int right=1;
        int ans=Integer.MAX_VALUE;
        int n=nums.length;
        int sum=0;
        for( right=0;right<n;right++){
    
            sum=sum+nums[right];
            if(sum>=target){
             ans=Math.min(ans,right-left+1);
                while(sum>=target){
                    sum=sum-nums[left];
                    left++;
                    if(sum>=target){
                    ans=Math.min(ans,right-left+1);
                    }
                }


        }
        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
}