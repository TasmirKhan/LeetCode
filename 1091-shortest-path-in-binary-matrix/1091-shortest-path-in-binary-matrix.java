class Solution {

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;

        // Starting or ending cell is blocked
        if (grid[0][0] == 1 || grid[n-1][n-1] == 1) {
            return -1;
        }

        // All 8 directions
        int[][] dir = {
            {-1,-1}, {-1,0}, {-1,1},
            { 0,-1},         { 0,1},
            { 1,-1}, { 1,0}, { 1,1}
        };

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0, 0});

        // Mark starting cell visited
        grid[0][0] = 1;

        int distance = 1;

        while (!q.isEmpty()) {

            int size = q.size();

            // Process current BFS level
            for (int k = 0; k < size; k++) {

                int[] curr = q.poll();

                int r = curr[0];
                int c = curr[1];

                // Destination reached
                if (r == n-1 && c == n-1) {
                    return distance;
                }

                // Explore 8 directions
                for (int[] d : dir) {

                    int nr = r + d[0];
                    int nc = c + d[1];

                    // Boundary check
                    if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                        continue;
                    }

                    // Blocked or already visited
                    if (grid[nr][nc] == 1) {
                        continue;
                    }

                    // Mark visited before adding to queue
                    grid[nr][nc] = 1;

                    q.offer(new int[]{nr, nc});
                }
            }

            // Move to next BFS level
            distance++;
        }

        return -1;
    }
}