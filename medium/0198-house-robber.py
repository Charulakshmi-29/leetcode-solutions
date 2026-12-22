# 198. House Robber
# Difficulty: Medium
# Topics: Array, Dynamic Programming
# Problem: https://leetcode.com/problems/house-robber/

class Solution:
    def rob(self, nums: List[int]) -> int:
        prev_rob=max_rob=0
        for i in nums:
            temp=max(max_rob,prev_rob+i)
            prev_rob=max_rob
            max_rob=temp
        return max_rob
