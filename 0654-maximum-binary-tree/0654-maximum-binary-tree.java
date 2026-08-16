class Solution {

    public TreeNode constructMaximumBinaryTree(int[] nums) {

        int n = nums.length;

        TreeNode[] stack = new TreeNode[n];
        int top = -1;

        for (int num : nums) {

            TreeNode curr = new TreeNode(num);

            // Elements smaller than current become its left subtree
            while (top >= 0 && stack[top].val < num) {
                curr.left = stack[top--];
            }

            // Current becomes right child of remaining stack top
            if (top >= 0) {
                stack[top].right = curr;
            }

            stack[++top] = curr;
        }

        // Bottom of the monotonic stack is the root
        return stack[0];
    }
}