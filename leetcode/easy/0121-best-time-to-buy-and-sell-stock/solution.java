class Solution 
{
    public int maxProfit(int[] prices) 
    {
        int buyPrice=Integer.MAX_VALUE;
        int maxPrice=0;

        for(int i=0;i<prices.length;i++)
        {
            buyPrice=Math.min(buyPrice,prices[i]);
            int profit=prices[i]-buyPrice;

            maxPrice=Math.max(profit,maxPrice);
        }

        return maxPrice;    
    }
}