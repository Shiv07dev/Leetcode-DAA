class Solution {
public:
    vector<int> pancakeSort(vector<int>& arr) {
        vector<int> ans;
        int n = arr.size();

        for (int size = n; size > 1; size--) {

            // Find largest element in unsorted part
            int maxIndex = 0;

            for (int i = 1; i < size; i++) {
                if (arr[i] > arr[maxIndex])
                    maxIndex = i;
            }

            // Already in correct position
            if (maxIndex == size - 1)
                continue;

            // Bring largest to front
            if (maxIndex != 0) {
                ans.push_back(maxIndex + 1);
                reverse(arr.begin(), arr.begin() + maxIndex + 1);
            }

            // Move largest to its final position
            ans.push_back(size);
            reverse(arr.begin(), arr.begin() + size);
        }

        return ans;
    }
};