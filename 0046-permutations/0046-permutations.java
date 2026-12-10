class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        help(nums,0,new ArrayList<>(),ans);
        return ans;
    }
    void help(int[] nums,int i,ArrayList<Integer> a,List<List<Integer>> ans ){
        if(i==nums.length) {
            ans.add(new ArrayList<>(a));
            return;
        }
        for(int j=0;j<nums.length;j++){
            if(a.contains(nums[j])) continue;
            a.add(nums[j]);
            help(nums,i+1,a,ans);
            a.remove(a.size()-1);
        }
    }
}