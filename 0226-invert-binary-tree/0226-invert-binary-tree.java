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
    private static void helper(TreeNode root, TreeNode res){
        if(root == null) return ;
        if(root.left != null){
            res.right = new TreeNode(root.left.val);
            helper(root.left,res.right);
        }
        if(root.right != null){
            res.left = new TreeNode(root.right.val);
            helper(root.right, res.left);
        }
    }
    public TreeNode invertTree(TreeNode root) {
        
        if(root == null) return root;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);

        return root;

        // if(root == null) return root ;
        // TreeNode res = new TreeNode(root.val);
        // helper(root, res);
        // return res;
    }
}