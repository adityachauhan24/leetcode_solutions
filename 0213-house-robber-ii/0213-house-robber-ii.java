class Solution {
    public int rob(int[] nums) {
        
        int n=nums.length;
        if(n == 1) return nums[0];
        int dp1[]=new int[n];
        int dp2[]=new int[n];

        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        return Math.max(help(nums,0,n-1,dp1),help(nums,1,n,dp2));
    }
    int help(int[] nums,int i,int e,int dp[]){
        if(i>=e) return 0;
        if(dp[i]!=-1) return dp[i];
        int take=nums[i]+help(nums,i+2,e,dp);
        int skip=help(nums,i+1,e,dp);
        return dp[i]=Math.max(take,skip);
    }
}