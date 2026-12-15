
class Pair {
    int x;
    int y;

    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && land[i][j] == 1) {
                    bfs(land, i, j, visited, ans);
                }
            }
        }
        int[][] rans = new int[ans.size()][4];
        int i = 0;
        for (ArrayList<Integer> x : ans) {
                 
            rans[i][0] = x.get(0);
            rans[i][1] = x.get(1);
            rans[i][2] = x.get(2);
            rans[i][3] = x.get(3);
            i++;

        }
        return rans;
    }

    void bfs(int[][] land, int i, int j, boolean[][] visited, ArrayList<ArrayList<Integer>> ans) {
        int m = land.length;
        int lx = i, ly = j;
        int n = land[0].length;
        int[][] dir = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(i, j));
        visited[i][j]=true;
        while (!q.isEmpty()) {
            Pair p = q.poll();
            lx=Math.max(p.x,lx);
            ly=Math.max(p.y,ly);
            int s = p.x;
            int t = p.y;

            for (int[] z : dir) {
                int x = s + z[0];
                int y = t + z[1];

                if (x > -1 && y > -1 && x < m && y < n && !visited[x][y] && land[x][y] == 1) {
                    q.offer(new Pair(x, y));
                    visited[x][y] = true;
                }
            }
        }
        ArrayList<Integer> al = new ArrayList<>();
        al.add(i);
        al.add(j);
        al.add(lx);
        al.add(ly);
        ans.add(al);

    }
}