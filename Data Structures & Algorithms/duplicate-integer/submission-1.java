class Solution {
    public boolean hasDuplicate(int[] nums) {
           Set<Integer> set= new HashSet<>();
           if(nums.length<2) return false;
        set.add(nums[0]);
        for(int i=1;i<nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);

        } 
        return false;
        
        
    }
}