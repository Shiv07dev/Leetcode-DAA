class Solution {
public:
    string removeKdigits(string num, int k) {
        string s;
        s.reserve(num.size());

        for (char c : num) {
            while (k && !s.empty() && s.back() > c) {
                s.pop_back();
                --k;
            }
            s.push_back(c);
        }

        while (k--) s.pop_back();

        int i = 0;
        while (i < s.size() && s[i] == '0') ++i;

        return i == s.size() ? "0" : s.substr(i);
    }
};