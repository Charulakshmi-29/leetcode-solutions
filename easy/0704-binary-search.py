# 704. Binary Search
# Difficulty: Easy
# Topics: Array, Binary Search
# Problem: https://leetcode.com/problems/binary-search/

class Solution(object):
    def search(self, nums, target):
        for i in range(len(nums)):
            if target==nums[i]:
                return i
        return -1
