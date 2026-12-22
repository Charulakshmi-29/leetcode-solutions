// 485. Max Consecutive Ones
// Difficulty: Easy
// Topics: Array
// Problem: https://leetcode.com/problems/max-consecutive-ones/

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max_count=0;
        int current_count=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                current_count++;
            }
            else{
                max_count=Math.max(current_count,max_count);
                current_count=0;
            }
        }
        return Math.max(current_count,max_count);
    }
}
