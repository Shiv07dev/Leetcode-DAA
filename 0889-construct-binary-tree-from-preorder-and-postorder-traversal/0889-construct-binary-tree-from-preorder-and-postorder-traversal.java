class Solution {

    private int[] preorder;
    private int[] postIndex;

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {

        this.preorder = preorder;

        int n = preorder.length;

        // Value -> index in postorder
        postIndex = new int[n + 1];

        for (int i = 0; i < n; i++) {
            postIndex[postorder[i]] = i;
        }

        return build(0, n - 1, 0, n - 1);
    }

    private TreeNode build(
            int preLeft,
            int preRight,
            int postLeft,
            int postRight) {

        if (preLeft > preRight) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preLeft]);

        // Single node
        if (preLeft == preRight) {
            return root;
        }

        /*
         * preorder[preLeft + 1] is the root of
         * the left subtree.
         */
        int leftRoot = preorder[preLeft + 1];

        // Find left subtree root in postorder
        int leftRootIndex = postIndex[leftRoot];

        // Number of nodes in left subtree
        int leftSize = leftRootIndex - postLeft + 1;

        // Build left subtree
        root.left = build(
            preLeft + 1,
            preLeft + leftSize,
            postLeft,
            leftRootIndex
        );

        // Build right subtree
        root.right = build(
            preLeft + leftSize + 1,
            preRight,
            leftRootIndex + 1,
            postRight - 1
        );

        return root;
    }
}