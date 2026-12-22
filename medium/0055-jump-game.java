// 55. Jump Game
// Difficulty: Medium
// Topics: Array, Dynamic Programming, Greedy
// Problem: https://leetcode.com/problems/jump-game/

class Solution {
    public boolean canJump(int[] nums) {
       int reachable = 0;
       for(int i = 0; i < nums.length; i ++) {
           if(i > reachable) return false;
           reachable = Math.max(reachable, i + nums[i]);
       } 
       return true;
    }
}
