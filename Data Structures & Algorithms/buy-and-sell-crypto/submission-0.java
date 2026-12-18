class Solution {
    public int maxProfit(int[] prices) {
        int currentProfit = 0;
        int start = 0;
        for(int end = 1; end < prices.length; end++) {
            while(prices[start] > prices[end]) {
                start++;
            }

            currentProfit = Math.max(currentProfit, prices[end] - prices[start]);
        }

        return currentProfit;
    }
}
