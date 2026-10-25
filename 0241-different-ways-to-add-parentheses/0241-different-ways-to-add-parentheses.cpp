class Solution {
public:
    unordered_map<string, vector<int>> memo;

    vector<int> solve(string s) {
        if (memo.count(s))
            return memo[s];

        vector<int> result;

        for (int i = 0; i < s.size(); i++) {

            if (s[i] == '+' || s[i] == '-' || s[i] == '*') {

                vector<int> left = solve(s.substr(0, i));
                vector<int> right = solve(s.substr(i + 1));

                for (int a : left) {
                    for (int b : right) {

                        if (s[i] == '+')
                            result.push_back(a + b);

                        else if (s[i] == '-')
                            result.push_back(a - b);

                        else
                            result.push_back(a * b);
                    }
                }
            }
        }

        // Expression contains only a number
        if (result.empty())
            result.push_back(stoi(s));

        return memo[s] = result;
    }

    vector<int> diffWaysToCompute(string expression) {
        return solve(expression);
    }
};