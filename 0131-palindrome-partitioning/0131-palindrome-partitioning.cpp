class Solution {
public:
    vector<vector<string>> ans;
    vector<string> path;
    vector<vector<bool>> palindrome;

    void backtrack(string& s, int start) {
        if (start == s.size()) {
            ans.push_back(path);
            return;
        }

        for (int end = start; end < s.size(); end++) {
            if (palindrome[start][end]) {
                path.push_back(s.substr(start, end - start + 1));

                backtrack(s, end + 1);

                path.pop_back();
            }
        }
    }

    vector<vector<string>> partition(string s) {
        int n = s.size();

        palindrome.assign(n, vector<bool>(n, false));

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s[i] == s[j] &&
                    (j - i <= 2 || palindrome[i + 1][j - 1])) {
                    palindrome[i][j] = true;
                }
            }
        }

        backtrack(s, 0);

        return ans;
    }
};