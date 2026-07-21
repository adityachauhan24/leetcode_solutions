class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int e=queries.length;
        int[] ans = new int[e];
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i]+nums[i-1];
        }

        for(int i=0;i<e;i++){
            int l=0;
            int h=n-1;
            while(l<=h){
                int m=l+(h-l)/2;
                if(nums[m]>queries[i]) h=m-1;
                else{
                    ans[i]=Math.max(ans[i],m+1);
                    l=m+1;
                }
            }
        }
        return ans;


        
        
    }
}