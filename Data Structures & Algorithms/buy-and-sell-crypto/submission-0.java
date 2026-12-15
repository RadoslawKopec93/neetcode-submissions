class Solution {
    public int maxProfit(int[] prices) {
       if(prices == null || prices.length == 1) {
        return 0;
       } 

       int profit = 0;
       for(int i = 0; i < prices.length; i++) {
            int value = prices[i];

            if(i < prices.length - 1) {
                for(int j = i+1; j < prices.length; j++) {
                    if((prices[j] - value) > profit) {
                        profit = prices[j] - value;
                    }    
                }    
            }
       }

       return profit > 0 ? profit : 0;
    }
}
