class Solution {
    public int fib(int n) {
        int[] dp=new int[3];
        if(n==1 || n==0)return n;
        dp[0]=0;
        dp[1]=1;
        int i=1;
         while(i<n){
            dp[2]=dp[1]+dp[0];
            dp[0]=dp[1];
            dp[1]=dp[2];
            i++;
         }
         return dp[2];
    }
}