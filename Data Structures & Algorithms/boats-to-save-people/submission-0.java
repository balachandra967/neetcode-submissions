class Solution {
    public int numRescueBoats(int[] p, int limit) {
        int n=p.length;
        int l=0;
        int r=n-1;
        Arrays.sort(p);
        int ans=0;
        while(l<=r){
            int sum=p[l]+p[r];
            if(sum>limit){
                ans++;
                r--;
            }else{
                ans++;
                l++;
                r--;
            }
        }
        return ans;
    }
}