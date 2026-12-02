class Solution {
    public int maximalSquare(char[][] matrix) {
        int ROWS = matrix.length;
        int COLS = matrix[0].length;

        int result = 0;

        for (int r = 0; r < ROWS; r++) {
            
            int side = 1;

            for (int c = 0; c < COLS; c++) {
                
                boolean valid = true;
                if (matrix[r][c] == '0') continue;

                while (r + side < ROWS && c + side < COLS) {
                    for (int rr = r; rr <= r + side; rr++) {
                        if (matrix[rr][c + side] == '0') {
                            valid = false;
                            break;
                        }
                    }
                    if (!valid) break;
                    
                    for (int cc = c; cc <= c + side; cc++) {
                        if (matrix[r + side][cc] == '0') {
                            valid = false;
                            break;
                        }
                    }

                    if (!valid) break;  
                    side++;
                }
                result = Math.max(result, side);
            }
        }
        return result * result;
    }
}