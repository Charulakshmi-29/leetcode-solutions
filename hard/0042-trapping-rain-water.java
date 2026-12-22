// 42. Trapping Rain Water
// Difficulty: Hard
// Topics: Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack
// Problem: https://leetcode.com/problems/trapping-rain-water/

class Solution {
    public int trap(int[] height) {
        int water=0;
        int left=0;
        int right=height.length-1;
        int leftmax=height[left];
        int rightmax=height[right];
        while(left<right){
            if(leftmax<rightmax){
                left++;
                leftmax=Math.max(leftmax,height[left]);
                water+=leftmax-height[left];
            }
            else{
                right--;
                rightmax=Math.max(rightmax,height[right]);
                water+=rightmax-height[right];
            }
        }
        return water;

    }
}
