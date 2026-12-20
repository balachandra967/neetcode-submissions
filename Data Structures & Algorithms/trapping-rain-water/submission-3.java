class Solution {
    public int trap(int[] height) {
        int total=0;
        int n=height.length;
        int l=0;
        int r=n-1;
        int leftmin=height[0];
        int rightmin=height[r];
        while(l<r){
            if(height[l]<height[r]){
                if(height[l]>leftmin){
                    leftmin=height[l];
                
                }
                total+=leftmin-height[l];
                l++;
            }else{
                if(height[r]>rightmin){
                    rightmin=height[r];
                }
                total+=rightmin-height[r];
                r--;
            }

        }
        return total;
        
    }
}
