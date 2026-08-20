class Solution {
public:
    string removeKdigits(string num, int k) {
        string st;

        for (char digit : num) {

            // Remove previous bigger digits
            while (k > 0 && !st.empty() && st.back() > digit) {
                st.pop_back();
                k--;
            }

            st.push_back(digit);
        }

        // If k is still remaining, remove from the end
        while (k > 0) {
            st.pop_back();
            k--;
        }

        // Remove leading zeros
        int i = 0;
        while (i < st.size() && st[i] == '0') {
            i++;
        }

        string ans = st.substr(i);

        return ans.empty() ? "0" : ans;
    }
};