class Solution {
    public int tribonacci(int n) {
        int[] dp=new int[4];
        dp[0]=0;
         dp[1]=1;
          dp[2]=1;
          int i=2;
          if(n<3)return dp[n];
        while(i<n){
            dp[3]=dp[1]+dp[0]+dp[2];
            dp[0]=dp[1];
            dp[1]=dp[2];
             dp[2]=dp[3];
             i++;
        }
        return dp[3];

    }
}