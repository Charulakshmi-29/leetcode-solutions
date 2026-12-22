# 268. Missing Number
# Difficulty: Easy
# Topics: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
# Problem: https://leetcode.com/problems/missing-number/

class Solution:
    def missingNumber(self, nums: List[int]) -> int:
        n = len(nums)
        return n * (n + 1) // 2 - sum(nums)
