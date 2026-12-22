// 121. Best Time to Buy and Sell Stock
// Difficulty: Easy
// Topics: Array, Dynamic Programming
// Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

class Solution {
    public int maxProfit(int[] prices) {
        int minPrice=prices[0];
        int maxProfit=0;
        for(int price : prices){
            //remember the lowest price
            minPrice=Math.min(minPrice,price);
            //calculate todays possible profit
            int profit=price-minPrice;
            //remember the highest profit
            maxProfit=Math.max(maxProfit,profit);
        }
        return maxProfit;
    }
}
