class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int n = arr.length;
        List<Integer> list = new ArrayList<>();
        for(int i = k; i < n; i++){
            if(x - arr[left] > arr[i] - x){
                left++;
            }else{
                break;
            }
        }
        for(int i = left; i < left + k; i++){
            list.add(arr[i]);
        }
        return list;
    }
}