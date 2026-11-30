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
    int preIndex = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        return helper(preorder, inorder, 0, inorder.length-1);
    }

    private TreeNode helper(int[] pre, int[] in, int start, int end){
        if(start > end) return null;
        int rootVal = pre[preIndex++];
        TreeNode root = new TreeNode(rootVal);
        int mid = start;
        while(mid <= end && in[mid] != rootVal){ mid++ ;}
        root.left = helper(pre, in, start, mid-1);
        root.right= helper(pre, in, mid+1, end);
        

        return root;


    }
}