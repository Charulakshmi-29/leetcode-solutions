// 209. Minimum Size Subarray Sum
// Difficulty: Medium
// Topics: Array, Binary Search, Sliding Window, Prefix Sum
// Problem: https://leetcode.com/problems/minimum-size-subarray-sum/

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int left=0;
	   int sum=0;
	   int min=Integer.MAX_VALUE;
	   for(int right=0;right<nums.length;right++) {
		    sum=sum+nums[right];
		    while(sum>=target){
		        min=Math.min(min,right-left+1);
		        sum=sum-nums[left];
		        left++;
		    }
		}
		if(min==Integer.MAX_VALUE) {
		    return 0;	
		}
		else {
		    return min;
		} 
    }
}
