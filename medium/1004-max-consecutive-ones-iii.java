// 1004. Max Consecutive Ones III
// Difficulty: Medium
// Topics: Array, Binary Search, Sliding Window, Prefix Sum
// Problem: https://leetcode.com/problems/max-consecutive-ones-iii/

class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int left =0;
        int zerocount=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0){
                zerocount++;
            }
            if(zerocount>k){
                if(nums[left]==0){
                    zerocount--;
                }
                left++;
            }
        }
        return n-left;
    }
}
