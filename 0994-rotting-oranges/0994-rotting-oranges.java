class Solution {
    public int orangesRotting(int[][] grid) {
        int ans = 0;
        int fresh = 0;
        Queue<int[]> q = new ArrayDeque<>();
        int row = grid.length, col = grid[0].length;

        for(int i = 0 ; i < row ; i++){
            for(int j = 0 ; j < col ; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j] == 1) fresh++;
            }
        }

        int[][] dir = {{-1,0}, {1,0}, {0, -1}, {0, 1}};
        while(!q.isEmpty() && fresh > 0){
            int n = q.size();
            boolean infected = false;
            for(int i = 0 ; i < n ; i++){
                
                int[] temp = q.poll();
                int r = temp[0], c = temp[1];

                for(int[] d : dir){
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if(nr < 0 || nc < 0 || nr >= row || nc >= col || grid[nr][nc] == 0 || grid[nr][nc] == 2) continue;
                    grid[nr][nc] = 2;
                    infected = true;
                    fresh--;
                    q.offer(new int[]{nr,nc});

                }
            }
           if(infected) ans++;
        }
        return fresh == 0? ans : -1;
    }
}