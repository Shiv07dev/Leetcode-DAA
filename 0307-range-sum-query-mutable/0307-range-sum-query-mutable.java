class NumArray {

    private final int[] tree;
    private final int[] nums;

    public NumArray(int[] nums) {
        int n = nums.length;

        this.nums = nums.clone();
        this.tree = new int[n + 1];

        // O(n) Fenwick tree construction
        for (int i = 1; i <= n; i++) {
            tree[i] += nums[i - 1];

            int parent = i + (i & -i);

            if (parent <= n) {
                tree[parent] += tree[i];
            }
        }
    }

    public void update(int index, int val) {

        int delta = val - nums[index];

        nums[index] = val;

        int i = index + 1;

        while (i < tree.length) {
            tree[i] += delta;
            i += i & -i;
        }
    }

    public int sumRange(int left, int right) {

        return prefixSum(right + 1) - prefixSum(left);
    }

    private int prefixSum(int i) {

        int sum = 0;

        while (i > 0) {
            sum += tree[i];
            i -= i & -i;
        }

        return sum;
    }
}