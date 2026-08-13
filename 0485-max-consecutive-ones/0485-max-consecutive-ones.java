class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int len=0;
        int i=0;
        while(i<nums.length){
            int c=0;
            while(i<nums.length && nums[i]!=0){
                c++;
                i++;
            }
            while(i<nums.length && nums[i]==0){
                i++;
            }
            len=Math.max(c,len);
        }
        return len;
    }
}