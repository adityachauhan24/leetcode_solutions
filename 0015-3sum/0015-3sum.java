class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            int a=i+1;
            int b=nums.length-1;
            while(a<b){

                if(nums[a]+nums[b]==-nums[i]){
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[a]);
                    temp.add(nums[b]);
                    ans.add(temp);
                    while(a<b && nums[a]==nums[a+1]) a++;
                    while(a<b && nums[b]==nums[b-1]) b--;
                    a++;
                    b--;
                }
                else if(nums[a]+nums[b]>-nums[i]){
                    b--;
                }else{
                    a++;
                    
                }

            }
            
        }
        return ans;
    }
}