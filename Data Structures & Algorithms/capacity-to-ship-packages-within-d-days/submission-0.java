class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int sum=0;
        int left=-1;
        for(int num: weights){
             left=Math.max(left,num);
             sum=sum+num;
            
        }
        
        int right=sum;
        while(left<right){
            int mid=left+(right-left)/2;
            int s=0;
            int d=0;
            for(int num:weights){
                s=s+num;
                if(s>mid){
                    s=num;
                    d=d+1;
                }
            }
            if(d+1<=days){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return left;
        
    }
}