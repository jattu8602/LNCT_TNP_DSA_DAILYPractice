class Solution {
    public int maxProfit(int[] prices) {
        int max = 0 ;
        int price = Integer.MAX_VALUE;

        int n =prices.length;
        for(int i = 0 ; i<n; i++){
            if(price>prices[i])price = prices[i];
            max = Math.max(max , prices[i]-price);
            
        }
        return max;
     
        
    }
}