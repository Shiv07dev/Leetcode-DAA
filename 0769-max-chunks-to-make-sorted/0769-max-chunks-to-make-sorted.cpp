// 3. Max Chunks To Make Sorted
// Time: O(n), Space: O(1)

class Solution {
public:
    int maxChunksToSorted(vector<int>& arr) {
        int chunks = 0;
        int mx = 0;

        for (int i = 0; i < arr.size(); i++) {
            mx = max(mx, arr[i]);

            if (mx == i)
                chunks++;
        }

        return chunks;
    }
};