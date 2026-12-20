class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set = new HashSet<>();
        
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);

        }
        int count=0;
        int max=0;
        for(int curr: set){
            if(!set.contains(curr-1)){
        count=1;
            
            while(set.contains(curr+1)){
                curr++;
                count++;
                

            }
            max=Math.max(count,max);
            }

        }
        return max;
    }
}
