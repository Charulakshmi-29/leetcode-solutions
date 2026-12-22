// 1480. Running Sum of 1d Array
// Difficulty: Easy
// Topics: Array, Prefix Sum
// Problem: https://leetcode.com/problems/running-sum-of-1d-array/

class Solution {
    public int[] runningSum(int[] nums) {
        int n =  nums.length;
        for(int i=1; i<=n-1; i++){
            nums[i] = nums[i-1] + nums[i];
            
        } 
        return nums;  
        
    }
}
