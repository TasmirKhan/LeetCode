/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    private void helper(Node root, List<Integer> lst){
        if(root == null) return ;
        lst.add(root.val);
        List<Node> temp = root.children;

        for(int i = 0 ; i < temp.size() ; i++){
            helper(temp.get(i), lst);
        }
        return ;
    }
    public List<Integer> preorder(Node root) {
        List<Integer> lst = new ArrayList<>();
        helper(root, lst);
        return lst;
    }
}