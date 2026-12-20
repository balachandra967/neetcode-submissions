class Solution {
    public boolean isPalindrome(String s) {
            String s1;
        
        s1=s.replaceAll("[^a-zA-Z0-9]", "");
        int l=0;
        int r=s1.length()-1;
        while(l<=r){
            if(Character.toLowerCase(s1.charAt(l))!=Character.toLowerCase(s1.charAt(r))){
            return false;
        }
        l++;
        r--;
    }
    return true;

}
}
