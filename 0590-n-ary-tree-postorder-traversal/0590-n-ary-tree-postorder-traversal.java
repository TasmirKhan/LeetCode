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
}
*/

class Solution {
    private void helper(Node root, List<Integer> lst){
        if(root == null) return ;
        List<Node> child = root.children;
        for(int i = 0 ; i < child.size() ; i++){
             helper(child.get(i), lst);
        }
        lst.add(root.val);
        return;
    }

    public List<Integer> postorder(Node root) {
        List<Integer> lst = new ArrayList<>();
        helper(root, lst);
        return lst;
    }
}