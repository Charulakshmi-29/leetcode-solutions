// 11. Container With Most Water
// Difficulty: Medium
// Topics: Array, Two Pointers, Greedy
// Problem: https://leetcode.com/problems/container-with-most-water/

class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int l=0;
        int r=n-1;
        int maxArea=0;
        while(l<=r){
            int h=Math.min(height[l],height[r]);
            int w=r-l;
            int area = h*w;
            maxArea=Math.max(area,maxArea);
            if(height[l]<=height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxArea;   
        
    }
}
