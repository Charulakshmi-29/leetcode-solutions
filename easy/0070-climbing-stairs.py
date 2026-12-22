# 70. Climbing Stairs
# Difficulty: Easy
# Topics: Math, Dynamic Programming, Memoization
# Problem: https://leetcode.com/problems/climbing-stairs/

class Solution:
    def climbStairs(self, n: int) -> int:
        if n==0 and n==1:
            return 1
        prev,curr=1,1
        for i in range(2,n+1):
            temp=curr
            curr=prev+curr
            prev=temp
        return curr
