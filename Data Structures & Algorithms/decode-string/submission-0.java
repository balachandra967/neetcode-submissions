
class Solution {
    public String decodeString(String s) {
        Stack<Integer> nums = new Stack<>();
        Stack<StringBuilder> strs = new Stack<>();

        StringBuilder sb = new StringBuilder();
        int k = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');

            } else if (ch == '[') {
                nums.push(k);
                strs.push(sb);

                sb = new StringBuilder();
                k = 0;

            } else if (ch == ']') {
                int count = nums.pop();
                StringBuilder prev = strs.pop();

                prev.append(sb.toString().repeat(count));

                sb = prev;

            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
