class Solution {

    public int[][] updateMatrix(int[][] mat) {

        int m = mat.length;
        int n = mat[0].length;

        Queue<int[]> q = new ArrayDeque<>();

        int[][] result = new int[m][n];

        // Initialize distances and collect all zero cells
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (mat[i][j] == 0) {
                    q.offer(new int[]{i, j});
                    result[i][j] = 0;
                } else {
                    result[i][j] = -1;
                }
            }
        }

        int[][] dir = {
            {-1, 0}, {1, 0},
            {0, -1}, {0, 1}
        };

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            for (int[] d : dir) {

                int nr = r + d[0];
                int nc = c + d[1];

                // Boundary check
                if (nr < 0 || nc < 0 || nr >= m || nc >= n) {
                    continue;
                }

                // Already visited
                if (result[nr][nc] != -1) {
                    continue;
                }

                result[nr][nc] = result[r][c] + 1;

                q.offer(new int[]{nr, nc});
            }
        }

        return result;
    }
}