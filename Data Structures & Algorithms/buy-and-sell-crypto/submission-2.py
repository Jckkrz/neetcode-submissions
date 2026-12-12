class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        profit = 0
        min_cost = prices[0]
        max_cost = 0

        for price in prices:
            profit = max(profit, price - min_cost)
            if price > max_cost:
                max_cost = price
            if min_cost > price:
                min_cost = price
        return profit
        