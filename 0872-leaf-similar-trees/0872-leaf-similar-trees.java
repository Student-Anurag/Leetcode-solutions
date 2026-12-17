class Solution {
    public void isSimilar(TreeNode root, List<Integer> res) {
        if(root == null) return;
        if(root.left == null && root.right == null) {
            // leaf node
            res.add(root.val);
            return;
        }
        isSimilar(root.left, res);
        isSimilar(root.right, res);
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> res1 = new ArrayList<>();
        List<Integer> res2 = new ArrayList<>();
        isSimilar(root1, res1);
        isSimilar(root2, res2);
        return res1.equals(res2);
    }
}