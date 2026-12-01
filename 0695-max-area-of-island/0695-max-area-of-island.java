class Solution {
    int area = 0;
    int temp ;
    private int dfs(int[][] grid, boolean[][] visited, int i , int j){
        if(i < 0 || i >= grid.length || j < 0 || j >= grid[0].length) return 0;
        if(grid[i][j] == 0 || visited[i][j]) return 0;
        visited[i][j] = true;
        int temp = 1;
        temp += dfs(grid, visited, i-1, j) ; 
        temp += dfs(grid, visited, i+1, j); 
        temp += dfs(grid, visited, i, j-1)  ; 
        temp += dfs(grid,visited, i, j+1) ; 
        return temp;
        
    }

    public int maxAreaOfIsland(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        boolean[][] visited = new boolean[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    
                    int curr = dfs(grid, visited, i, j);
                    area = Math.max(area, curr);
                }
            }
        }
        return area;
    }
}