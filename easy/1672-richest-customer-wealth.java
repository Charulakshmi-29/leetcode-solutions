// 1672. Richest Customer Wealth
// Difficulty: Easy
// Topics: Array, Matrix
// Problem: https://leetcode.com/problems/richest-customer-wealth/

class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=Integer.MIN_VALUE;
        for(int row=0;row<accounts.length;row++){
            int sum=0;
            for(int account=0;account<accounts[row].length;account++){
                sum+=accounts[row][account];
                if(sum>max){
                    max=sum;
                }
            }
        }
        return max;
    }
}
