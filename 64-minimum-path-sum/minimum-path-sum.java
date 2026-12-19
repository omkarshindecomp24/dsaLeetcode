class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                int m=Integer.MAX_VALUE,n=Integer.MAX_VALUE;
                if(i-1>-1)m=dp[i-1][j];
                if(j-1>-1)n=dp[i][j-1];
              if(m!=n) {
                     dp[i][j]=grid[i][j]+Math.min(m,n);
              }else if( m==Integer.MAX_VALUE && n==Integer.MAX_VALUE){
                 dp[i][j]=grid[i][j];
              }else{
                 dp[i][j]=grid[i][j]+Math.min(m,n);

              }
            }
        }
            return dp[grid.length-1][grid[0].length-1];
        
    }
}