# 191. Number of 1 Bits
# Difficulty: Easy
# Topics: Divide and Conquer, Bit Manipulation
# Problem: https://leetcode.com/problems/number-of-1-bits/

class Solution:
    def hammingWeight(self, n: int) -> int:
        res=0
        for i in range(32):
            if(n>>i)&1:
                res+=1
        return res
