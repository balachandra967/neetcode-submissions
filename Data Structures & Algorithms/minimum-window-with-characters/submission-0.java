class Solution {
    public String minWindow(String s, String t) {
        int[] freq = new int[128];
        int n = t.length();

        for (int i = 0; i < n; i++) {
            freq[t.charAt(i)]++;
        }

        int n1 = s.length();
        int minlength = Integer.MAX_VALUE;
        int[] f = new int[128];

        int left = 0;
        int count = 0;
        int start = left;

        for (int i = 0; i < n1; i++) {

            char ch = s.charAt(i);
            f[ch]++;

            if (f[ch] <= freq[ch]) {
                count++;
            }

            while (count == n) {

                if (i - left + 1 < minlength) {
                    minlength = i - left + 1;
                    start = left;
                }

                char c = s.charAt(left);
                f[c]--;

                if (f[c] < freq[c]) {
                    count--;
                }

                left++;
            }
        }

        if (minlength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minlength);
    }
}