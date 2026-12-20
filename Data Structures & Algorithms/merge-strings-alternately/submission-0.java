class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb= new StringBuilder();
        int n=word1.length();
        int m=word2.length();
        int x=Math.max(n,m);
        int y=Math.min(n,m);
        for(int i=0;i<y;i++){
            sb.append(word1.charAt(i));
              sb.append(word2.charAt(i));


        }
        if(n>m){
            for(int i=y;i<n;i++){
                sb.append(word1.charAt(i));
            }
        }else{
             for(int i=y;i<m;i++){
                sb.append(word2.charAt(i));
            }
        }
        return sb.toString();
    }
}