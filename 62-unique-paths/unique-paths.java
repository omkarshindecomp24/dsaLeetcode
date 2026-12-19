class Solution {
    public int uniquePaths(int m, int n) {
        int[][] grid= new int[m][n];
        grid[0][0]=1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
               if(i==0 && j==0)continue;
                recurse(grid,i,j);
            }
        }
        return grid[m-1][n-1];

    }
    void recurse(int[][]  grid,int i,int j){
        int sum=0;
        if(i-1>-1)sum+=grid[i-1][j]==0?1:grid[i-1][j];
        if(j-1>-1)sum+=grid[i][j-1]==0?1:grid[i][j-1];
        grid[i][j]=sum;
    }
}