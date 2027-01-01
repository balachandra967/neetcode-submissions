class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq= new int[26];
        int left=0;
        int max=0;
        int maxfreq=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'A']++;
            maxfreq=Math.max(maxfreq,freq[s.charAt(i)-'A']);
            while(i-left+1-maxfreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            max=Math.max(max,i-left+1);
        }
return max;
        
    }
}
