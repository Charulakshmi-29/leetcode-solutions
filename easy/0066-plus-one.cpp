// 66. Plus One
// Difficulty: Easy
// Topics: Array, Math
// Problem: https://leetcode.com/problems/plus-one/

class Solution {
public:
    vector<int> plusOne(vector<int>& digits) {
        int n = digits.size();

        // increment last digit
        digits[n - 1]++;

        // handle incrementing 9
        for (int i = n - 1; (i > 0) && (digits[i] > 9); i--) {
            if (digits[i] > 9) {
                digits[i] = 0;
                digits[i - 1]++;
            }
        }

        // handle integer overflow by adding one more digit
        if (digits[0] > 9) {
            digits[0] = 0;
            digits.insert(digits.begin(), 1);
        }

        return digits;
    }
};
