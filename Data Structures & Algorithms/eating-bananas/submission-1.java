class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=0;
        int n=piles.length;
        for(int i=0;i<n;i++){
            max=Math.max(max,piles[i]);
        }
        int left=1;
        int right=max;
        long sum=0;
        int min=max;
        while(left<right){
            int mid=left+(right-left)/2;
            int ha=0;
            for(int num: piles){
                ha=ha+(num+mid-1)/mid;

            }
            if(ha<=h){
        
                right=mid;
            }else{
                left=mid+1;
            }

        }
        
        return left;
    }
}
