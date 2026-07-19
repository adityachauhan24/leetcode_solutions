class Solution {
    public long[] findPrefixScore(int[] nums) {
        int max=-1;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            nums[i]=nums[i]+max;
        }
        long[] ans=new long[nums.length];
        ans[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            ans[i]=ans[i-1]+nums[i];
        }
        return ans;
    }
}