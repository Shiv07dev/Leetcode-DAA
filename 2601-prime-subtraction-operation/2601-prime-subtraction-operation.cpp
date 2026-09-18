// Prime Subtraction Operation
// Time: O(n + M log log M)
// Space: O(M)
// Optimized using Sieve of Eratosthenes

class Solution {
public:
    bool primeSubOperation(vector<int>& nums) {
        int mx = *max_element(nums.begin(), nums.end());

        vector<bool> isPrime(mx + 1, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i * i <= mx; ++i) {
            if (isPrime[i]) {
                for (int j = i * i; j <= mx; j += i)
                    isPrime[j] = false;
            }
        }

        int prev = 0;

        for (int x : nums) {
            int limit = x - prev;

            // Need prime p such that:
            // x - p > prev
            // p < x - prev
            int p = 0;

            for (int i = limit - 1; i >= 2; --i) {
                if (isPrime[i]) {
                    p = i;
                    break;
                }
            }

            int current = x - p;

            if (current <= prev)
                return false;

            prev = current;
        }

        return true;
    }
};