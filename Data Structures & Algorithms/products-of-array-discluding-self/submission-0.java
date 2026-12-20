class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix= new int[nums.length];
        int n=nums.length;
        prefix[0]=1;
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]*nums[i-1];

        }
        int[] res= new int[n];
        int l=1;
        for(int i=n-1;i>=0;i--){
            res[i]=prefix[i]*l;
            l=l*nums[i];
        }
        return res;
    }
}  
