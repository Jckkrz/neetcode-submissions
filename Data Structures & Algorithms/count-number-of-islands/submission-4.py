
from typing import List

class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        islands = 0

        for row in range(len(grid)):
            for column in range(len(grid[0])):
                if grid[row][column] == '1':
                    islands += 1
                    self.islandSinker(grid, row, column)

        return islands

    def islandSinker(self, grid: List[List[str]], row: int, column: int):
        if row < 0 or column < 0 or row >= len(grid) or column >= len(grid[0]):
            return

        if grid[row][column] == '0':
            return

        grid[row][column] = '0'

        self.islandSinker(grid, row + 1, column)
        self.islandSinker(grid, row, column + 1)
        self.islandSinker(grid, row - 1, column)
        self.islandSinker(grid, row, column - 1)
