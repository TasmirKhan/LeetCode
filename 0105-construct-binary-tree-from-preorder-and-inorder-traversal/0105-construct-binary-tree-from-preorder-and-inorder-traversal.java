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
    HashMap<Integer,Integer> map;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap<>();
        for(int i = 0 ; i < inorder.length; i++){
            map.put(inorder[i],i);
        }
        return helper(preorder, 0,  inorder.length-1);
    }

    private TreeNode helper(int[] pre, int start, int end){
        if(start > end) return null;
        int rootVal = pre[preIndex++];
        TreeNode root = new TreeNode(rootVal);
        int mid = map.get(rootVal);
        // while(mid <= end && in[mid] != rootVal){ mid++ ;}
        root.left = helper(pre, start, mid-1);
        root.right= helper(pre, mid+1, end);
        
        return root;


    }
}