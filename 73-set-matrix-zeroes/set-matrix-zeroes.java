class Solution {
    public void setZeroes(int[][] matrix) {
        HashSet<Integer> hs1 = new HashSet<>();
        HashSet<Integer> hs2 = new HashSet<>();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    hs1.add(i);
                    hs2.add(j);
                }
            }
        }
        for (int x : hs2) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][x] = 0;
            }
        }
        for (int x : hs1) {
            for (int i = 0; i < matrix[0].length; i++) {
                matrix[x][i] = 0;
            }
        }
    }

}