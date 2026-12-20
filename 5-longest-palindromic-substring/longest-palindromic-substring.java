class Solution {
    public String longestPalindrome(String s) {
        int start = 0, maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int k = 0; k < 2; k++) {
                int l = i, r = i + k;
                while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                    l--;
                    r++;
                }
                if (r - l - 1 > maxLen) {
                    maxLen = r - l - 1;
                    start = l + 1;
                }
            }
        }
        return s.substring(start, start + maxLen);
    }
}