class Solution {
    public int maxProfit(int[] num) {
        int n= num.length;
      int  min=num[0];
        int prev=num[0];
       int max=0;
       int total=0;
        for(int i=1;i<n;i++){
        
          if(num[i]>num[i-1]){
        total+=num[i]-num[i-1];
            

        }
        }
        
return total;
        
    }
}