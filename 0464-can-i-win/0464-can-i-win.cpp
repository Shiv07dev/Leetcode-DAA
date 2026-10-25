class Solution {
public:
    int n, target;
    vector<int> memo;

    bool solve(int mask, int sum) {
        if (sum >= target) return false;

        if (memo[mask] != -1)
            return memo[mask];

        for (int i = 1; i <= n; i++) {
            int bit = 1 << (i - 1);

            if ((mask & bit) == 0) {
                if (!solve(mask | bit, sum + i)) {
                    return memo[mask] = true;
                }
            }
        }

        return memo[mask] = false;
    }

    bool canIWin(int maxChoosableInteger, int desiredTotal) {
        n = maxChoosableInteger;
        target = desiredTotal;

        int total = n * (n + 1) / 2;

        if (total < target) return false;
        if (target <= 0) return true;

        memo.assign(1 << n, -1);

        return solve(0, 0);
    }
};