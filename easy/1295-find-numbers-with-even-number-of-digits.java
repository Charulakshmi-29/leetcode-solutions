// 1295. Find Numbers with Even Number of Digits
// Difficulty: Easy
// Topics: Array, Math
// Problem: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

class Solution {
    public int findNumbers(int[] nums) {
        int answer=0;
        for(int num:nums){
            int digits;
            if(num==0){
                digits=1;
            }else{
                digits=(int) Math.log10(Math.abs(num))+1;
            }
            if(digits%2==0){
                answer++;
            }
        }
        return answer;
    }
}
