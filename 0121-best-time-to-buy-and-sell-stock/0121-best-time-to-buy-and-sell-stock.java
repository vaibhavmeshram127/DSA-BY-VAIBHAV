class Solution {
    public int maxProfit(int[] prices) {
        int buy=Integer.MAX_VALUE;
        int sell=Integer.MIN_VALUE;
        int profit=0;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<buy){
                buy=prices[i];
                continue;
            }
            if(prices[i]>buy){
                sell=prices[i];
                int p=sell-buy;
                if(p>profit){
                    profit=p;
                    
                }
                sell=prices[i];
            }
        }
        return profit;
        
    }
}