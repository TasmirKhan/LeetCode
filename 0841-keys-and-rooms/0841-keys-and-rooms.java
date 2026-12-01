class Solution {
    
    private void dfs(List<List<Integer>> rooms, boolean[] visitedRooms, int current){
        if(visitedRooms[current] ) return ;
        visitedRooms[current] = true;
        List<Integer> val = rooms.get(current);
        for(int i = 0 ; i < val.size() ; i++){
            dfs(rooms, visitedRooms, val.get(i));
        }    
    }

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visitedRooms = new boolean[n];
        dfs(rooms, visitedRooms, 0);
        
        for(boolean x : visitedRooms){
            if(!x) return false;
        }
        return true;

    }
}