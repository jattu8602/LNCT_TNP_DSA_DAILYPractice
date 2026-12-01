import java.util.*;
class Solution {
    public int uniquePathsWithObstacles(int[][] obs) {
        int n = obs.length;
        int m = obs[0].length;
        int[][] dp = new int[n][m];
        for(int[] row: dp){
            Arrays.fill(row, -1);

        }
        return ways(n-1, m-1, dp, obs);

        
    }
    public int ways(int row, int col, int[][] dp , int[][] obs){
        if(row<0 || col<0){
            return 0;
        }
        if(obs[row][col]==1){
            return 0;
        }
        if(row==0 && col==0){
            return 1;
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        dp[row][col] = ways(row-1, col, dp , obs) + ways(row, col-1, dp, obs);
        return dp[row][col];
    }
}