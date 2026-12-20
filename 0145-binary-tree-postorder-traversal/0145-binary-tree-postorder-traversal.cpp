class Solution {
public:
    vector<int> ans;

    void postorder(TreeNode* root) {

        if (root == NULL)
            return;

        // 1. Visit left subtree
        postorder(root->left);

        // 2. Visit right subtree
        postorder(root->right);

        // 3. Visit root
        ans.push_back(root->val);
    }

    vector<int> postorderTraversal(TreeNode* root) {

        ans.clear();

        postorder(root);

        return ans;
    }
};