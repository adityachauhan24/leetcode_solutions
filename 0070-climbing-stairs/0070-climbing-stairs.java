class Solution {
    public int climbStairs(int n) {
        int dp[]=new int[n];
        Arrays.fill(dp, -1);
        return help(n,0,dp);
    }
    int help(int n,int i,int[] dp){
        if(i==n) return 1;
        if(i>n) return 0;
        if(dp[i]!=-1) return dp[i];
        return dp[i]=help(n,i+1,dp)+help(n,i+2,dp);
    }
}