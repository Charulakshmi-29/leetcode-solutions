// 410. Split Array Largest Sum
// Difficulty: Hard
// Topics: Array, Binary Search, Dynamic Programming, Greedy, Prefix Sum
// Problem: https://leetcode.com/problems/split-array-largest-sum/

class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0;
        int high=0;
        for(int num:nums){
            low=Math.max(low,num);
            high+=num;
        }
        while(low<high){
            int mid=low+(high-low)/2;
            int pieces=countPieces(nums,mid);
            if (pieces>k){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return low;
    }
    public int countPieces(int[] nums, int maxSum){
        int pieces=1;
        int sum=0;
        for(int num:nums){
            if(sum+num>maxSum){
                pieces++;
                sum=num;
            }
            else{
                sum+=num;
            }
        }
        return pieces;
    }

        
    
}
