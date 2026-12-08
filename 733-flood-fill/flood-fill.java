class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        boolean[][] visited = new boolean[image.length][image[0].length];
        bfs(visited, image, sr, sc, color);
        return image;

    }

    void bfs(boolean[][] visited, int[][] image, int sr, int sc, int color) {
        visited[sr][sc] = true;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] { sr, sc });
        int p=image[sr][sc];
       image[sr][sc]=  color;
        while (!q.isEmpty()) {
            int[] ans = q.poll();
            image[ans[0]][ans[1]] = color;
            for (int[] x : relatives(ans[0], ans[1], image)) {
                if (x[0] == -1 || x[1] == -1)
                    continue;
                if (x[0] < visited.length && x[1] < visited[0].length && !visited[x[0]][x[1]] && image[x[0]][x[1]]==p) {
                    visited[x[0]][x[1]] = true;
                    q.offer(new int[] { x[0], x[1] });
                }
            }
        }

    }

    int[][] relatives(int x, int y, int[][] image) {
        int[][] ans = new int[4][2];
        if (x + 1 < image.length) {
            ans[0] = new int[] { x + 1, y };
        } else {
            ans[0] = new int[] { -1, -1 };
        }
        if (y + 1 < image[0].length) {
            ans[1] = new int[] { x, y + 1 };
        } else {
            ans[1] = new int[] { -1, -1 };
        }

        if (y - 1 > -1) {
            ans[2] = new int[] { x, y - 1 };
        } else {
            ans[2] = new int[] { -1, -1 };
        }

        if (x - 1 > -1) {
            ans[3] = new int[] { x - 1, y };
        } else {
            ans[3] = new int[] { -1, -1 };
        }

        return ans;
    }

}