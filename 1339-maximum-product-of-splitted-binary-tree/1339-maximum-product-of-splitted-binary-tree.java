class Solution {
    long sum = 0;
    long maxProduct = 0;
    public int totalSum(TreeNode root) {
        if(root == null) return 0;
        int leftSum = totalSum(root.left);
        int rightSum = totalSum(root.right);
        long subtreeSum = root.val + leftSum + rightSum; // s1
        long remainingSubtreeSum = sum - subtreeSum;    // s2
        maxProduct = Math.max(maxProduct, subtreeSum * remainingSubtreeSum);
        return (int)subtreeSum;
    }
    public int maxProduct(TreeNode root) {
        if(root == null) return 0;
        maxProduct = 0;
        sum = totalSum(root);
        totalSum(root);
        return (int)(maxProduct % 1000000007);
    }
}