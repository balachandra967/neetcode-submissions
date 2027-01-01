class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if(k==0) return false;
        int n=nums.length;
        HashSet<Integer> set = new HashSet<>();
        int prev=nums[0];
        int start=0;
        
        for(int i=0;i<n;i++){
           int window=i-start;
           if(window>k){
            start++;
            set.remove(prev);
           }
           prev=nums[start];
           if(set.contains(nums[i])) return true;
           set.add(nums[i]);

        }
        return false;
        
    }
}