class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];

        for(int[] row:dp){
            java.util.Arrays.fill(row, -1);
        }

        dp[0][0] = grid[0][0];

        return sum(n-1, m-1, dp , grid);
    }
    public int sum(int row, int col , int[][] dp, int[][] grid){
        if(row<0 || col<0)return Integer.MAX_VALUE;
        if(dp[row][col]!=-1)return dp[row][col];
        dp[row][col] = grid[row][col] + Math.min(sum(row-1, col, dp , grid), sum(row, col-1, dp, grid));
        return dp[row][col];
    }
}