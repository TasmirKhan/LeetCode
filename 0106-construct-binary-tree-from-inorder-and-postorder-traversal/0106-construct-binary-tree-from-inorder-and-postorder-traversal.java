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
    int postIdx;
    HashMap<Integer,Integer> map;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        map = new HashMap<>();
        postIdx = inorder.length - 1;
        for(int i = 0 ; i < inorder.length ; i++){
            map.put(inorder[i], i);
        }
        return helper(postorder,0, inorder.length-1);
    }

    private TreeNode helper(int[] post, int start, int end){
        if(start > end) return null;
        int rootVal = post[postIdx--];
        TreeNode root = new TreeNode(rootVal);
        int mid = map.get(rootVal);
        root.right= helper(post,mid+1, end);
        root.left = helper(post,start, mid-1);
        return root;
    }

}