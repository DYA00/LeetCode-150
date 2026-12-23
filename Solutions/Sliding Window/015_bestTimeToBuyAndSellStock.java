// Solution for the problem, Best time to buy and sell stock in Sliding Window.
class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int bestPrice = prices[0];

        for (int price : prices) {
            maxProfit = Math.max(maxProfit, price - bestPrice);
            bestPrice = Math.min(bestPrice, price);
        }

        return maxProfit;
    }
}
