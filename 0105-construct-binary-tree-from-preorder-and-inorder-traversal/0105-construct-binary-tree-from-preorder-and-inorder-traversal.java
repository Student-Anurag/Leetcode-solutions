class Solution {
    private int idx = 0;
    public TreeNode solve(int[] preorder, int[] inorder, int start, int end) {
        if(start > end) return null;
        int rootVal = preorder[idx];
        int i = start;
        for(; i<=end; i++) {
            if(inorder[i] == rootVal) {
                break;
            }
        }
        idx++;
        TreeNode root = new TreeNode(rootVal);
        root.left = solve(preorder, inorder, start, i-1);
        root.right = solve(preorder, inorder, i+1, end);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        idx = 0;
        return solve(preorder, inorder, 0, n-1);
    }
}