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
    public List<Integer> largestValues(TreeNode root) {
          List<Integer> res  = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        if(root == null) return res;
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            int val = Integer.MIN_VALUE;
            for(int i = 0 ; i < n ; i++){
                TreeNode curr = q.poll();
                val = Math.max(curr.val, val);
                if(curr.left != null) q.offer(curr.left);
                if(curr.right != null) q.offer(curr.right);
            }
            res.add(val);
        } 
        return res;
    }
}