class Solution {
    public void solve(TreeNode root, List<Integer> temp, int targetSum, List<List<Integer>> ans) {
        if(root == null) return;
        temp.add(root.val);
        targetSum -= root.val;
        // check if leaf node
        if(root.left == null && root.right == null) {
            if(targetSum == 0) {
                ans.add(new ArrayList<>(temp));
            }
        } else {
            solve(root.left, temp, targetSum, ans);
            solve(root.right, temp, targetSum, ans);
        }
        temp.remove(temp.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve(root, temp, targetSum, ans);
        return ans;
    }
}