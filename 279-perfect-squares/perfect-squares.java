class Solution {
    public int numSquares(int n) {
        int[] dp=new int[10000+1];
        Arrays.fill(dp,-1);
        return  recurse(n,dp);
    }
   int recurse(int n,int[] dp){
    if(dp[n]!=-1)return dp[n];
    if(n==2)return 2;
    if(n==1)return 1;
    if(n==3)return 3;
           int k=(int)Math.sqrt(n);
           if(k*k==n)return 1;
        int min=10000;
       for(int i=k;i>=1;i--){
         min=Math.min(recurse(n-(i*i),dp),min);
       }
           
        return  dp[n]= min+1;
  }
}