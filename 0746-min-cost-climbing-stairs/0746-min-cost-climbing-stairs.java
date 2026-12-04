class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int dp[]=new int[cost.length];
        Arrays.fill(dp, -1);
        return Math.min(help(cost,0,dp),help(cost,1,dp));
    }
    int help(int[] cost,int i,int dp[]){
        if(i>=cost.length) return 0;
        if(dp[i]!=-1) return dp[i];
        dp[i]=cost[i]+Math.min(help(cost,i+1,dp),help(cost,i+2,dp));
        return dp[i];
    }

}