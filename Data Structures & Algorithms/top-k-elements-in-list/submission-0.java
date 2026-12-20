class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> set = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            set.put(nums[i],set.getOrDefault(nums[i],0)+1);
        }
        int[] arr = new int[set.size()];
        int l=0;
        for(int i: set.keySet()){
            arr[l++]=set.get(i);
        }
        Arrays.sort(arr);
        int[] res= new int[k];
        l=0;
        int threshold = arr[set.size() - k];
        for(int key: set.keySet()){
            if(set.get(key) >= threshold && l < k){
                res[l++]=key;
            }
        }
        return res;
    }
}