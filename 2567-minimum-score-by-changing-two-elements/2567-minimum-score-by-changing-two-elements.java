class Solution {
    public int minimizeSum(int[] nums) {
        int n=nums.length-1;
        Arrays.sort(nums);
        int a=nums[n]-nums[2];
        int b=nums[n-1]-nums[1];
        int c=nums[n-2]-nums[0];
        return Math.min(a,Math.min(b,c));
    }
}