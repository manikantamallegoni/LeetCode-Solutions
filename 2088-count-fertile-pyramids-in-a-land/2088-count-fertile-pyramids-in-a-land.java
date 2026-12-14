class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Create a vertically flipped copy for inverse pyramids
        int[][] reversed = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }
        
        return count(grid) + count(reversed);
    }
    
    private int count(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] dp = new int[m][n];
        
        for (int i = 0; i < m; i++) {
            dp[i] = mat[i].clone();
        }
        
        int total = 0;
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    int minBelow = Math.min(dp[i + 1][j - 1], 
                                   Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                    dp[i][j] = 1 + minBelow;
                    total += dp[i][j] - 1;
                }
            }
        }
        
        return total;
    }
}
