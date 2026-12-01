class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        return ways(m-1 , n-1, dp);

    }
    public int ways(int row, int col , int[][] dp){
        if(row<0 || col<0){
            return 0;
        }
        if(row==0 && col==0){
            return 1;

        }
        if(dp[row][col]!=0){
            return dp[row][col];
        }
        dp[row][col] = ways(row-1, col, dp) + ways(row, col-1, dp);
        return dp[row][col];
    }
}