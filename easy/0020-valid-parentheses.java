// 20. Valid Parentheses
// Difficulty: Easy
// Topics: String, Stack, Bracket Sequences
// Problem: https://leetcode.com/problems/valid-parentheses/

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){
                st.push(ch);
            }   
            else{
                if(st.isEmpty()){
                    return false;
                }
                char top=st.peek();
                if(ch==')' && top=='('){
                    st.pop();
                }
                else if(ch==']' && top=='['){
                    st.pop();
                }
                else if(ch=='}' && top=='{'){
                    st.pop();
                }
                else{
                    return false;
                }
            }         

        }
        return st.isEmpty();
        
    }
}
