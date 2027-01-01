class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left=0;
        int max=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            if(set.contains(s.charAt(i))){
                while(set.contains(s.charAt(i))){
                    
                    set.remove(s.charAt(left));
                    left++;
                }
            }
            max=Math.max(max,i-left+1);
            set.add(s.charAt(i));
        }

        return max;
    }
}
