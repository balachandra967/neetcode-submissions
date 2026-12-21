class Solution {
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int left=-1;
        int right=0;
        for(int i=0;i<n;i++){
            left=Math.max(left,nums[i]);
            right+=nums[i];
        }
    
        int res=Integer.MAX_VALUE;
        while(left<=right){
            int mid=left+(right-left)/2;
            int sum=0;
            int j=1;
            for(int i=0;i<n;i++){
                if(sum+nums[i]>mid){
                    j++;
                    sum=nums[i];
                }else{
                sum=sum+nums[i];
                }
                
            }
            if(j<=k){
                res=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
return res;
        
    }
}