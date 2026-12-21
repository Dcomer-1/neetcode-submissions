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
    we can use dfs to return on the same subtrees and check to see if the 
    value of that node is the same


 
 */

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return dfs(p,q) ;
    }

    public boolean dfs(TreeNode left, TreeNode right){
        if(left == null && right == null ){
            return true;
        }

        if(left != null && right != null && left.val == right.val){
            return dfs(left.left, right.left) && dfs(left.right, right.right);
        }else{
            return false;
        }
        
    }
}
