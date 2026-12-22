// 26. Remove Duplicates from Sorted Array
// Difficulty: Easy
// Topics: Array, Two Pointers
// Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-array/

class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        int j=0;
        int n=nums.size();
        for(int i=1;i<n;i++){
            if(nums[j]!=nums[i]){
                nums[++j]=nums[i];
            }
        }
        return ++j;
    }
};
