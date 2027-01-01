class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq= new int[26];
        int n=s1.length();
        int n2=s2.length();
        for(int i=0;i<n;i++){
            freq[s1.charAt(i)-'a']++;
        }
        int left=0;
        int[] f= new int[26];
        int t=0;
        for(int i=0;i<n2;i++){
            f[s2.charAt(i)-'a']++;
            int window=i-left+1;
            if(window>=n){
             for(int j=0;j<26;j++){
                if(f[j]!=freq[j]){
                    f[s2.charAt(left)-'a']--;
                    left++;
                    t=1;

                    break;
                }
             }
             if(t!=1)
                return true;
             t=0;
            }
        }
        return false;
        
    }
}
