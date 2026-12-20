class Solution {
public:
    vector<int> ans;

    void preorder(TreeNode* root) {

        if (root == NULL)
            return;

        // 1. Visit root
        ans.push_back(root->val);

        // 2. Visit left subtree
        preorder(root->left);

        // 3. Visit right subtree
        preorder(root->right);
    }

    vector<int> preorderTraversal(TreeNode* root) {

        ans.clear();

        preorder(root);

        return ans;
    }
};