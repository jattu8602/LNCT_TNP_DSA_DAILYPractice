class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1)return nums[n-1];
        int skipLast = solve(nums, 0 , n-2);
        int skipFirst = solve(nums ,1, n-1 );
        return Math.max(skipLast , skipFirst);

        
    }
    public int solve(int[] nums, int start , int end){
        int[] dp = new int[end+1];
        if(start==end)return nums[end];
        dp[start] = nums[start];
        dp[start+1] = Math.max(nums[start+1] ,dp[start] );
        for(int i = start+2 ; i<=end;i++ ){
            int rob = dp[i-2] + nums[i];
            int skip = dp[i-1];
            dp[i] = Math.max(rob , skip);
        }
        return dp[end];

    }


}