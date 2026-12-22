// 3. Longest Substring Without Repeating Characters
// Difficulty: Medium
// Topics: Hash Table, String, Sliding Window
// Problem: https://leetcode.com/problems/longest-substring-without-repeating-characters/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        for(int i=0;i<s.length();i++){
            String temp="";
            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(temp.indexOf(ch)!=-1){
                    break;
                }
                temp+=ch;
            }
            max=Math.max(max,temp.length());
        }
        return max;
        
    }
}
