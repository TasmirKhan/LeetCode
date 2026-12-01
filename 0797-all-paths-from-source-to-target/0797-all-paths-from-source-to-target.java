class Solution {
    private void dfs(int[][]graph, int curr, int goal, List<Integer> lst, List<List<Integer>> path){

        
        lst.add(curr); 
        if(curr == goal){
            path.add(new ArrayList<>(lst));
            lst.remove(lst.size() - 1);
            return; 
        }
        for(int x : graph[curr]){
            dfs(graph, x, goal, lst, path);
        }

        lst.remove(lst.size() - 1);       
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> paths = new ArrayList<>();
        List<Integer> lst = new ArrayList<>();
        dfs(graph, 0, graph.length - 1, lst, paths);
        
        return paths;

    }
}