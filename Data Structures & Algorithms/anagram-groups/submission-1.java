class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int[][] freq = new int[strs.length][26];
        for(int i=0;i<strs.length;i++){
            for(int j=0;j<strs[i].length();j++){
                freq[i][strs[i].charAt(j) - 'a']++;
            }
        }
        List<List<String>> res = new ArrayList<>();
        boolean[] added = new boolean[strs.length];
        for(int i=0;i<strs.length;i++){
            if(added[i]) continue;
            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            added[i] = true;
            for(int j=i+1;j<strs.length;j++){
                if(added[j] || strs[i].length() != strs[j].length()) continue;
                int z = 1;
                for(int k=0;k<26;k++){
                    if(freq[i][k] != freq[j][k]){
                        z = 0;
                        break;

                    }

                }
                if(z == 1){
                    group.add(strs[j]);
                    added[j] = true;
                }
            }
            res.add(group);
        }
        return res;
    }
}
