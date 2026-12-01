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
    public int maxLevelSum(TreeNode root) {
        if(root == null) return 0;
        int level = 0;
        int ansLevel = 0;
        int max = Integer.MIN_VALUE;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            level++;
            int sum = 0;
            for(int i = 0 ; i < n ; i++){
                TreeNode temp = q.poll();
                sum += temp.val;
                if(temp.left != null){ q.add(temp.left); }
                if(temp.right != null){ q.add(temp.right); }
            }
            if(sum > max){ max = sum ; ansLevel = level;}
        }

        return ansLevel;
    }
}