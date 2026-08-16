class Solution {

    private ListNode current;

    public TreeNode sortedListToBST(ListNode head) {

        // Store the starting point
        current = head;

        // Find length of linked list
        int n = 0;
        ListNode temp = head;

        while (temp != null) {
            n++;
            temp = temp.next;
        }

        // Build balanced BST
        return buildTree(0, n - 1);
    }

    private TreeNode buildTree(int left, int right) {

        // No elements
        if (left > right) {
            return null;
        }

        // Find middle
        int mid = left + (right - left) / 2;

        // Build left subtree first
        TreeNode leftTree = buildTree(left, mid - 1);

        // Current list node becomes root
        TreeNode root = new TreeNode(current.val);

        // Move linked-list pointer
        current = current.next;

        // Attach left subtree
        root.left = leftTree;

        // Build right subtree
        root.right = buildTree(mid + 1, right);

        return root;
    }
}