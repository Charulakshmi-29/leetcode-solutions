// 724. Find Pivot Index
// Difficulty: Easy
// Topics: Array, Prefix Sum
// Problem: https://leetcode.com/problems/find-pivot-index/

class Solution {
    public int pivotIndex(int[] nums) {
        long total=0;
        long leftsum=0;
        for(int value:nums){
            total=total+value;
        }
        int pivot=-1;
        for(int i=0;i<nums.length;i++){
            long rightsum=total-leftsum-nums[i];
            if(leftsum==rightsum){
                pivot=i;
                break;
            }
            leftsum=leftsum+nums[i];
        }
        return pivot;

    }
}
