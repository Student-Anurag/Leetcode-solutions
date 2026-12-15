class Solution {
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        // Using bfs
        if(depth == 1) {
            TreeNode newRoot = new TreeNode(val);
            newRoot.left = root;
            return newRoot;
        }
        Queue<TreeNode> q = new LinkedList<>();
        int curr = 1;
        q.add(root);
        while(! q.isEmpty()) {
            int n = q.size();
            if(curr == depth - 1) {
                while(n > 0) {
                    TreeNode node = q.poll();
                    TreeNode leftTemp = node.left;
                    TreeNode rightTemp = node.right;
                    node.left = new TreeNode(val);
                    node.right = new TreeNode(val);
                    node.left.left = leftTemp;
                    node.right.right = rightTemp;
                    n--;
                }
                break;  // no need to go deeper
            }
            while(n > 0) {
                TreeNode node = q.poll();
                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
                n--;
            }
            curr++; // once per level
        }
        return root;
    }
}