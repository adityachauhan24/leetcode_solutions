class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0,j=0,minlen=Integer.MAX_VALUE,sum=0;
        int n=nums.length;

        while(j<n && sum<target){
            sum=sum+nums[j++];
        }
        j--;

        while(i<n && j<n){
            int len=j-i+1;
            if(sum>=target) minlen=Math.min(len,minlen);
            sum=sum-nums[i];
            i++;j++;
            while(j<n && sum<target){
                sum=sum+nums[j++];
            }
            j--;
        }

        if (minlen == Integer.MAX_VALUE) return 0;
        return minlen;

    }
}