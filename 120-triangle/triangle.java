class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        Integer[][] dp = new Integer[triangle.size()][triangle.get(triangle.size() - 1).size()];
         
         return recurse(0, 0, triangle, dp);
    }

    int recurse(int i, int j, List<List<Integer>> triangle, Integer[][] dp) {
           if(i==dp.length){
            return 0;
           }
           if(dp[i][j]!=null){
            return dp[i][j];
           }
           int a=recurse( i+1,  j,  triangle,  dp);
           int b=recurse( i+1,  j+1,  triangle,  dp);
           dp[i][j]=Math.min(triangle.get(i).get(j)+a,triangle.get(i).get(j)+b);
       return dp[i][j];
    }
}