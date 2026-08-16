class Solution {

    public TreeNode constructMaximumBinaryTree(int[] nums) {

        int n = nums.length;
        TreeNode[] stack = new TreeNode[n];

        int top = -1;

        for (int i = 0; i < n; i++) {

            TreeNode curr = new TreeNode(nums[i]);

            while (top >= 0 && stack[top].val < nums[i]) {
                curr.left = stack[top--];
            }

            if (top >= 0) {
                stack[top].right = curr;
            }

            stack[++top] = curr;
        }

        return stack[0];
    }
}