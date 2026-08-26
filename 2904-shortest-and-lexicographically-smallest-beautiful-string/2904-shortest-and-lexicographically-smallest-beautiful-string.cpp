class Solution {
public:
    string shortestBeautifulSubstring(string s, int k) {
        int n = s.size();

        int left = 0;
        int ones = 0;

        string ans = "";

        for (int right = 0; right < n; right++) {

            if (s[right] == '1') {
                ones++;
            }

            // We have more than k ones,
            // so move left until we have at most k.
            while (ones > k) {
                if (s[left] == '1') {
                    ones--;
                }
                left++;
            }

            // Exactly k ones
            if (ones == k) {

                // Remove leading zeros.
                while (left <= right && s[left] == '0') {
                    left++;
                }

                string current = s.substr(left, right - left + 1);

                // First valid substring
                if (ans.empty()) {
                    ans = current;
                }
                // Shorter substring
                else if (current.length() < ans.length()) {
                    ans = current;
                }
                // Same length -> lexicographically smaller
                else if (current.length() == ans.length() && current < ans) {
                    ans = current;
                }
            }
        }

        return ans;
    }
};