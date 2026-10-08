class Solution {
public:
    bool isPalindrome(int x) {
        // Negative numbers are not palindrome
        if (x < 0)
            return false;

        // Numbers ending in 0 are not palindrome (except 0)
        if (x % 10 == 0 && x != 0)
            return false;

        int rev = 0;

        // Reverse only half of the number
        while (x > rev) {
            rev = rev * 10 + x % 10;
            x /= 10;
        }

        // Even digits: x == rev
        // Odd digits: x == rev / 10
        return x == rev || x == rev / 10;
    }
};