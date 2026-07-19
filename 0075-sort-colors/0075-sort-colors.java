class Solution {
    public void sortColors(int[] nums) {
        int zc=0;
        int oc=0;
        int tc=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) zc++;
            if(nums[i]==1) oc++;
            if(nums[i]==2) tc++;
        }
        int a=0;
        while (a<nums.length){
            while(zc>0){
                nums[a++]=0;
                zc--;
            }
            while(oc>0){
                nums[a++]=1;
                oc--;
            }
            while(tc>0){
                nums[a++]=2;
                tc--;
            }
        }
        
    }
}