class Solution {
    public boolean solve(TreeNode root, int sum) {
        if(root == null) return false;
        sum -= root.val;
        if(root.left == null && root.right == null) {
            if(sum == 0) return true;
            else return false;
        }
        return solve(root.left, sum) || solve(root.right, sum);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return solve(root, targetSum);
    }
}