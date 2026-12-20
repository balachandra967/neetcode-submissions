class Solution {
    public boolean isAnagram(String s, String t) {
          int[] freq = new int[26];
        int size = 0;
        if(s.length()!=t.length()){
            return false;
        }

        
        for (int i = 0; i < s.length(); i++) {
             freq[s.charAt(i) - 97]++;
}
           for (int i = 0; i < s.length(); i++) {
freq[t.charAt(i) - 97]--;}
              for (int i = 0; i < s.length(); i++) {
              if (freq[s.charAt(i) - 97] != 0)
    return false;}
              return true;

    }
}
