class Solution {
    public long[] findPrefixScore(int[] nums) {
        int max=-1;
        long[] ans=new long[nums.length];
        for(int i=0;i<nums.length;i++){
            
            if(max<nums[i]){
                max=nums[i];
            }
            ans[i]=nums[i]+max;
        }
        
        
        for(int i=1;i<nums.length;i++){
            ans[i]=ans[i-1]+ans[i];
        }
        return ans;
    }
}