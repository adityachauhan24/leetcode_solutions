class Solution {
    public int numOfPairs(String[] nums, String target) {
        int c=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(target.equals(nums[i]+nums[j])){
                    c++;
                }
                if(target.equals(nums[j]+nums[i])) {
                    c++;
                }
            }
        }
        return c;
    }
}