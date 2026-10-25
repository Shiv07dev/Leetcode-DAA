class Solution {
public:
    vector<string> result;
    string current;
    int n;

    void backtrack(int open, int close) {
        // Complete valid combination
        if (open == n && close == n) {
            result.push_back(current);
            return;
        }

        // Add '(' if we still have opening brackets
        if (open < n) {
            current.push_back('(');
            backtrack(open + 1, close);
            current.pop_back();
        }

        // Add ')' only if there is an unmatched '('
        if (close < open) {
            current.push_back(')');
            backtrack(open, close + 1);
            current.pop_back();
        }
    }

    vector<string> generateParenthesis(int n) {
        this->n = n;
        backtrack(0, 0);
        return result;
    }
};