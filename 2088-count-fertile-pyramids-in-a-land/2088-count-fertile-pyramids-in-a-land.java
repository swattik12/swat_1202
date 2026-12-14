class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Reverse grid vertically to reuse the same helper for inverse pyramids
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i].clone();
        }
        
        return countNormalPyramids(grid) + countNormalPyramids(reversedGrid);
    }
    
    private int countNormalPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        
        // Initialize bottom row
        for (int c = 0; c < n; c++) {
            dp[m - 1][c] = grid[m - 1][c];
        }
        
        // Fill DP table from bottom to top
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (c > 0 && c < n - 1) {
                        dp[r][c] = 1 + Math.min(dp[r + 1][c], 
                                       Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]));
                    } else {
                        dp[r][c] = 1;
                    }
                    // Add all pyramids of height >= 2 with apex at (r, c)
                    total += dp[r][c] - 1;
                }
            }
        }
        
        return total;
    }
}