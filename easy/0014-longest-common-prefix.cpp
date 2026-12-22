// 14. Longest Common Prefix
// Difficulty: Easy
// Topics: Array, String, Trie
// Problem: https://leetcode.com/problems/longest-common-prefix/

#include <vector>
#include <string>
#include <algorithm>
using namespace std;

class Solution {
public:
    string longestCommonPrefix(vector<string>& strs) {
        if (strs.empty()) return "";

        sort(strs.begin(), strs.end()); // Lexicographically sort the strings

        string s1 = strs.front();       // First string after sorting
        string s2 = strs.back();        // Last string after sorting
        int idx = 0;

        while (idx < s1.size() && idx < s2.size()) {
            if (s1[idx] == s2[idx]) {
                idx++;
            } else {
                break;
            }
        }

        return s1.substr(0, idx); // Common prefix between first and last
    }
};
