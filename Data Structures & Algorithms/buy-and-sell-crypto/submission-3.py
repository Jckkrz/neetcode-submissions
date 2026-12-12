class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        profit = 0
        min_cost = prices[0]

        for price in prices:
            profit = max(profit, price - min_cost)
            if min_cost > price:
                min_cost = price
        return profit
        