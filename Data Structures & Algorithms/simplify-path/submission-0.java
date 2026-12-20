class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] arr = path.split("/");

        for (String s : arr) {

            if (s.equals("") || s.equals(".")) {
                continue;
            }

            else if (s.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            }

            else {
                st.push(s);
            }
        }

        StringBuilder res = new StringBuilder();

        for (String s : st) {
            res.append("/");
            res.append(s);
        }

        return res.length() == 0 ? "/" : res.toString();
    }
}