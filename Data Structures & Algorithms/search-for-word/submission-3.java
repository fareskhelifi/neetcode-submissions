class Solution {
    private int ROWS;
    private int COLS;
    public boolean exist(char[][] board, String word) {
        ROWS = board.length;
        COLS = board[0].length;
        boolean[][] visited = new boolean[ROWS][COLS];

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c] == word.charAt(0)) {
                    if (dfs(0, r, c, board, word, visited)) return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int index, int r, int c, char[][] board, String word, boolean[][] visited) {
        if (index >= word.length()) return true;
        if (r >= ROWS || r < 0 || c >= COLS || c < 0 || visited[r][c]) return false;
        if (board[r][c] != word.charAt(index)) return false;

        visited[r][c] = true;

        boolean found = dfs(index + 1, r + 1, c, board, word, visited) ||
            dfs(index + 1, r - 1, c, board, word, visited) || 
            dfs(index + 1, r, c + 1, board, word, visited) || 
            dfs(index + 1, r, c - 1, board, word, visited);

        visited[r][c] = false;
        return found;
    }
}
