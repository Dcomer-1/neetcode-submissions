/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxDepth(TreeNode root) {
        int dp = 0;
        int maxDepth = bfs(root, dp);

        return maxDepth;
    }

    public int bfs(TreeNode root, int depth){
        if(root == null){
            return depth; 
        }

        int leftDepth = bfs(root.left, depth + 1);
        int rightDepth = bfs(root.right, depth + 1);

        return Math.max(leftDepth, rightDepth);
    }
}
