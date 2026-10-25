class Solution {
public:
    bool wordBreak(string s, vector<string>& wordDict) {
        int n = s.size();

        unordered_set<string> dict(wordDict.begin(), wordDict.end());

        int maxLen = 0;
        for (string& word : wordDict)
            maxLen = max(maxLen, (int)word.size());

        vector<bool> dp(n + 1, false);
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int len = 1; len <= maxLen && len <= i; len++) {
                if (!dp[i - len])
                    continue;

                if (dict.count(s.substr(i - len, len))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
};