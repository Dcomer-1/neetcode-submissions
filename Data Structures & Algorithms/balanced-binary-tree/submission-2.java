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

/* 
    It sounds like all you need to do for this is dfs
    track the depth of each subtree and if either one is greater than the other
    by one return false

*/
class Solution {
    public boolean isBalanced(TreeNode root) {
        return dfs(root) != -1;
    }

    public int dfs(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftDp = dfs(root.left);
        if(leftDp == -1){
            return -1;
        }
        int rightDp = dfs(root.right);
        if(rightDp == -1){
            return -1;
        }
        if(Math.abs(leftDp - rightDp ) > 1){
            return -1;
        }
        return Math.max(leftDp, rightDp) + 1;
    }
}
