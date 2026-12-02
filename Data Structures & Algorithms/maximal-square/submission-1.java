class Solution {
    public int maximalSquare(char[][] matrix) {
        int ROWS = matrix.length;
        int COLS = matrix[0].length;

        int result = 0;

        int[][] dp = new int[ROWS + 1][COLS + 1];

        for (int r = ROWS - 1; r >= 0; r--) {
            for (int c = COLS - 1; c >= 0; c--) {
                if (matrix[r][c] == '1') {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c], Math.min(dp[r][c + 1], dp[r + 1][c + 1]));
                    result = Math.max(result, dp[r][c]);
                }
            }
        }
        return result * result;
    }
}