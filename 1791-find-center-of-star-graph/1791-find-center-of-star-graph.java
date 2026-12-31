class Solution {
    public int findCenter(int[][] edges) {
        int [] edge1 = edges[0];
        int[] edge2 = edges[1];

        int a = edge1[0], b = edge1[1];

        if( edge2[0] == a || edge2[0] == b) return edge2[0];
        
        if( edge2[1] == a || edge2[1] == b) return edge2[1];

        return -1;

    }
}