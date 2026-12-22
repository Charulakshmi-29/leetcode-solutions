// 58. Length of Last Word
// Difficulty: Easy
// Topics: String
// Problem: https://leetcode.com/problems/length-of-last-word/

class Solution {
public:
    int lengthOfLastWord(string s) {
        int len=0;
        for(int i=s.size()-1;i>=0;i--){
            if(s[i]!=' '){
                len++;
            }
            else if(len>0){
                break;
            }
        
        }
        return len;
    }
    
};
