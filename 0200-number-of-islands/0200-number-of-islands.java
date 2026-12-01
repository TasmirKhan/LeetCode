class Solution {

    private void bfs(char[][] grid, boolean[][]visited, int i , int j){
        if(visited[i][j] || grid[i][j] == '0') return ;
        visited[i][j] = true;
        int row = grid.length, col = grid[0].length;
        if(i > 0) bfs(grid, visited, i-1,j);
        if(i < row-1) bfs(grid, visited, i+1, j);
        if(j > 0) bfs(grid, visited, i, j-1);
        if(j < col-1) bfs(grid, visited, i , j+1);
    }

    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        boolean[][] visited = new boolean[row][col];
        int count = 0; 
        for(int i = 0 ; i < row ; i++){
            for(int j = 0 ; j < col ; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    bfs(grid,visited,i,j);
                    count++;
                }
            }
        }
        return count;
    }
}