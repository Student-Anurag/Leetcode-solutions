class Solution {
    private int maxDiff = -1;
    public void maxDiffUtil(TreeNode root, TreeNode child) {
        if(root == null || child == null) return;
        maxDiff = Math.max(maxDiff, Math.abs(root.val - child.val));
        maxDiffUtil(root, child.left);
        maxDiffUtil(root, child.right);
    }
    public void findMaxDiff(TreeNode root) {
        if(root == null) return;
        maxDiffUtil(root, root.left);
        maxDiffUtil(root, root.right);
        findMaxDiff(root.left);
        findMaxDiff(root.right);
    }
    public int maxAncestorDiff(TreeNode root) {
        maxDiff = -1;
        findMaxDiff(root);
        return maxDiff;
    }
}