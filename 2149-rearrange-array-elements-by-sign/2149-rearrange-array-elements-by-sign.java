class Solution {
    public int[] rearrangeArray(int[] nums) {
        int res[]=new int[nums.length];
        int neg=1,pos=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                res[pos]=nums[i];
                pos+=2;
            }

            else{
                res[neg]=nums[i];
                neg+=2;
            }
        }
        return res;
}
}