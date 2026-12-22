# 4. Median of Two Sorted Arrays
# Difficulty: Hard
# Topics: Array, Binary Search, Divide and Conquer
# Problem: https://leetcode.com/problems/median-of-two-sorted-arrays/

class Solution(object):
    def findMedianSortedArrays(self, nums1, nums2):
        l=nums1+nums2
        l.sort()
        n=len(l)
        if n%2!=0:
            return l[n//2]
        else:
            return (l[n/2]+ l[(n/2)-1])/2.0
