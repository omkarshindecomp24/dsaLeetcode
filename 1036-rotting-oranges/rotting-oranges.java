class Solution {
    public int orangesRotting(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int max = -1, fresh = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new int[] { i, j });
                }
                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        if (fresh == 0)
            return 0;

        int[] ans = bfs(grid, q, fresh);
        if (ans[1] != 0) {
            return -1;
        } else {
            return ans[0];
        }
    }

    int[] bfs(int[][] grid, Queue<int[]> q, int fresh) {
        // int[] ans=new int[2];
        int[][] dir = { { 1, 0 }, { -1, 0 }, { 0, -1 }, { 0, 1 } };
        int size = q.size();
        int count = -1;

        while (!q.isEmpty()) {
             size = q.size();
            for (int i = 0; i < size; i++) {
                int[] ans = q.poll();
                for (int[] d : dir) {
                    int xn = ans[0] + d[0];
                    int yn = ans[1] + d[1];

                    if (xn > -1 && yn > -1 && xn < grid.length && yn < grid[0].length) {
                        if (grid[xn][yn] == 1) {
                            q.offer(new int[] { xn, yn });

                            grid[xn][yn] = 2;
                            fresh--;

                        }
                    }
                }

            }
            count++;
        }
        return new int[] { count, fresh };
    }
}