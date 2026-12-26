class Solution {
    public String longestPalindrome(String s) {
        int resLength = 0, start = 0;
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    if (j - i + 1 < 3 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                        if (j - i + 1 > resLength) {
                            resLength = j - i + 1;
                            start = i;
                        }
                        
                    }
                }
            }
        }
        return s.substring(start, start + resLength);
    }
}
