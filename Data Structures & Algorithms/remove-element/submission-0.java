class Solution {
    public int removeElement(int[] nums, int val) {
        int k=0;
        int n=nums.length;
        int[] res= new int[n];
        for(int i=0;i<n;i++){
            if(nums[i]!=val){
                res[k++]=nums[i];
            }
        }
        for(int i=0;i<k;i++){
        
                nums[i]=res[i];
            
        }
        return k;

        
    }
}