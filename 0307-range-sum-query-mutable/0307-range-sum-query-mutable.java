class NumArray {

    private int[] tree;
    private int[] nums;

    public NumArray(int[] nums) {
        int n = nums.length;

        this.nums = nums;
        this.tree = new int[n + 1];

        // O(n) Fenwick Tree construction
        for (int i = 1; i <= n; i++) {
            tree[i] += nums[i - 1];

            int j = i + (i & -i);

            if (j <= n) {
                tree[j] += tree[i];
            }
        }
    }

    public void update(int index, int val) {

        int delta = val - nums[index];

        nums[index] = val;

        for (int i = index + 1; i < tree.length; i += i & -i) {
            tree[i] += delta;
        }
    }

    public int sumRange(int left, int right) {

        int sum = 0;

        // Prefix sum up to right
        for (int i = right + 1; i > 0; i -= i & -i) {
            sum += tree[i];
        }

        // Subtract prefix before left
        for (int i = left; i > 0; i -= i & -i) {
            sum -= tree[i];
        }

        return sum;
    }
}