class Solution {
    public int maxProfit(int[] prices) {

        int len=prices.length;
        int profit=0;
        int max=-1;

        for(int i=len-1;i>=0;i--){
            profit=Math.max(profit,max-prices[i]);
            max=Math.max(max,prices[i]);

        }

        return profit;
        
    }
}
