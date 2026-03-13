class Solution {
    public int maxProfit(int[] prices) {
        
        int profit = 0;
        int minimo = prices[0];
        for(int i = 1; i < prices.length; i++){
            int lucroAgora = prices[i] - minimo; 
            if(lucroAgora > profit){
                profit = lucroAgora;
            }
        minimo = Math.min(minimo, prices[i]);
        }

        return profit;
    }
}