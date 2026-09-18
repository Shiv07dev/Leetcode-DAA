// 2. Prime Subtraction Operation
// O(n * sqrt(max(nums))) approximately

class Solution {
public:
    bool isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    bool primeSubOperation(vector<int>& nums) {
        int prev = 0;

        for (int x : nums) {
            int best = x;

            // Find the largest prime < x
            // such that x - prime > prev.
            for (int p = x - 1; p >= 2; p--) {
                if (isPrime(p) && x - p > prev) {
                    best = x - p;
                    break;
                }
            }

            if (best <= prev)
                return false;

            prev = best;
        }

        return true;
    }
};