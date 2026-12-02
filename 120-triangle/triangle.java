class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        Integer[][] dp = new Integer[n][n];
        return ways(0 , 0 ,dp , triangle );

        
    }
    public int ways(int row, int col , Integer[][] dp , List<List<Integer>> triangle){
        
        int current = triangle.get(row).get(col);
        if(row==triangle.size()-1){
            return current;
        }
        if(dp[row][col]!=null){

            return dp[row][col];
        }
        dp[row][col] = current + Math.min(ways(row+1, col, dp , triangle) , ways(row+1, col+1, dp , triangle));
        return dp[row][col];


    }
}