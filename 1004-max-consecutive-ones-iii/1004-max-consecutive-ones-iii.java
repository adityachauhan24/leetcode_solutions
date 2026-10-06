class Solution {
    public int longestOnes(int[] nums, int k) {
        int start=0;
        int end=0;
        int z=0;
        int max=0;
        while(end<nums.length){
            if(nums[end]==0){
                z++;
            }
            while(z>k){
                if(nums[start]==0){
                    z--;
                }
                start++;
            }
            max=Math.max(max,end-start+1);
            end++;
        }
        return max;
    }
}