# 136. Single Number
# Difficulty: Easy
# Topics: Array, Bit Manipulation
# Problem: https://leetcode.com/problems/single-number/

class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        res=0
        for n in nums:
            res^=n
        return res
