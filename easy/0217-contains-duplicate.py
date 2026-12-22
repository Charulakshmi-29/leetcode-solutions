# 217. Contains Duplicate
# Difficulty: Easy
# Topics: Array, Hash Table, Sorting
# Problem: https://leetcode.com/problems/contains-duplicate/

class Solution:
    def containsDuplicate(self, nums: List[int]) -> bool:
        nums.sort()
        n = len(nums)
        for i in range(1, n):
            if nums[i] == nums[i - 1]:
                return True
        return False
