// 34. Find First and Last Position of Element in Sorted Array
// Difficulty: Medium
// Topics: Array, Binary Search
// Problem: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=findFirst(nums,target);
        int last=findLast(nums,target);
        return new int[]{first,last};
    }
        public int findFirst(int[] nums, int target){
            int low=0;
            int high=nums.length-1;
            int ans=-1;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(target==nums[mid]){
                    ans=mid;
                    //target found, but there maybe another target on left
                    high=mid-1;
                }
                else if(target<nums[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            return ans;

        }
        public int findLast(int[] nums, int target){
            int low=0;
            int high=nums.length-1;
            int ans=-1;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(target==nums[mid]){
                    ans=mid;
                    //target found, but there maybe another target on right
                    low=mid+1;
                }
                else if(target<nums[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            return ans;

        }

        
}
