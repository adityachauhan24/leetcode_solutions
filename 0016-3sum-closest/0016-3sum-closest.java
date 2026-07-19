class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int ansdiff=Integer.MAX_VALUE;
        int ans=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            int a=i+1;
            int b=nums.length-1;
            
            while(a<b){
                int s=nums[i]+nums[a]+nums[b];
                int diff=Math.abs(target-s);
                if(ansdiff>diff){
                    ansdiff=diff;
                    ans=s;
                }

                if(s<target){
                    a++;
                }else{
                    b--;
                }
                
            }
        }
        return ans;

    }
}