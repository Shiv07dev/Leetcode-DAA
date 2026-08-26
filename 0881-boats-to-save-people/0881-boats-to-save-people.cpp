class Solution {
public:
    int numRescueBoats(vector<int>& people, int limit) {

        sort(people.begin(), people.end());

        int left = 0;
        int right = people.size() - 1;

        int boats = 0;

        while (left <= right) {

            // Try to pair lightest with heaviest
            if (people[left] + people[right] <= limit) {
                left++;
            }

            // Heaviest person gets a boat
            right--;

            boats++;
        }

        return boats;
    }
};