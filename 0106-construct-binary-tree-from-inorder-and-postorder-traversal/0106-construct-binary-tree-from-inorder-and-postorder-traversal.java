class Solution {

    private int postIndex;
    private HashMap<Integer, Integer> inorderMap;

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        int n = inorder.length;

        // Store value -> index in inorder
        inorderMap = new HashMap<>(n);

        for (int i = 0; i < n; i++) {
            inorderMap.put(inorder[i], i);
        }

        // Start from the last element of postorder
        postIndex = n - 1;

        return build(postorder, 0, n - 1);
    }

    private TreeNode build(int[] postorder, int left, int right) {

        // No elements
        if (left > right) {
            return null;
        }

        // Last element of postorder is the root
        int rootValue = postorder[postIndex--];

        TreeNode root = new TreeNode(rootValue);

        // Find root position in inorder
        int rootIndex = inorderMap.get(rootValue);

        /*
         * IMPORTANT:
         * Since we are traversing postorder backwards:
         * Root -> Right -> Left
         *
         * So build RIGHT first.
         */

        root.right = build(postorder, rootIndex + 1, right);

        root.left = build(postorder, left, rootIndex - 1);

        return root;
    }
}