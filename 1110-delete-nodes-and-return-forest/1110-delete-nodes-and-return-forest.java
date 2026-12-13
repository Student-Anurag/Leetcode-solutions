class Solution {
    public TreeNode deleteHelper(TreeNode root, Set<Integer> set, List<TreeNode> res) {
        if(root == null) return null;
        root.left = deleteHelper(root.left, set, res);
        root.right = deleteHelper(root.right, set, res);
        if(set.contains(root.val)) {
            if(root.left != null) {
                res.add(root.left);
            }
            if(root.right != null) {
                res.add(root.right);
            }
            return null;
        } else {
            return root;
        }
    }
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        List<TreeNode> res = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int ele : to_delete) {
            set.add(ele);
        }
        TreeNode newRoot = deleteHelper(root, set, res);
        if(newRoot != null) res.add(newRoot);
        return res;
    }
}