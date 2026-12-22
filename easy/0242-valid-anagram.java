// 242. Valid Anagram
// Difficulty: Easy
// Topics: Hash Table, String, Sorting
// Problem: https://leetcode.com/problems/valid-anagram/

class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!=t.length()){
        return false;
       } 
       char[] a=s.toCharArray();
       char[] b=t.toCharArray();

       Arrays.sort(a);
       Arrays.sort(b);
       return Arrays.equals(a,b);
    }
}
