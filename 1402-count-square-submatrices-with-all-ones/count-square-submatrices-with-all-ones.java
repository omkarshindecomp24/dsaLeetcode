class Solution {
    public int countSquares(int[][] matrix) {
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==1) addmin(matrix,i,j);
            }
        }
         for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                sum+=matrix[i][j];
            }
        }
        return sum;
    }
    void addmin(int[][] matrix,int i,int j){
        int a=0,b=0,c=0;
        if(i-1>-1 )  a=matrix[i-1][j];
        if(j-1>-1 )  b=matrix[i][j-1];
        if(i-1>-1 && j-1>-1 )  c=matrix[i-1][j-1];
        matrix[i][j]+= Math.min(Math.min(a,b),c);

    }
}