class Solution {
public:
    int mctFromLeafValues(vector<int>& arr) {
        vector<int> st;
        st.push_back(INT_MAX);

        int cost = 0;

        for (int x : arr) {
            while (st.back() <= x) {
                int mid = st.back();
                st.pop_back();

                cost += mid * min(st.back(), x);
            }

            st.push_back(x);
        }

        while (st.size() > 2) {
            int mid = st.back();
            st.pop_back();

            cost += mid * st.back();
        }

        return cost;
    }
};