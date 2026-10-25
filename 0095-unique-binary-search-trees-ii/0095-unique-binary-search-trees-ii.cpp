class Solution {
public:
    vector<TreeNode*> generateTrees(int n) {
        if (n == 0) return {};
        return build(1, n);
    }

    vector<TreeNode*> build(int l, int r) {
        vector<TreeNode*> ans;

        if (l > r) {
            ans.push_back(nullptr);
            return ans;
        }

        for (int root = l; root <= r; root++) {
            vector<TreeNode*> left = build(l, root - 1);
            vector<TreeNode*> right = build(root + 1, r);

            for (auto L : left) {
                for (auto R : right) {
                    TreeNode* node = new TreeNode(root);
                    node->left = L;
                    node->right = R;
                    ans.push_back(node);
                }
            }
        }

        return ans;
    }
};