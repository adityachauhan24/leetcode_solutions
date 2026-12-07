class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> a=new ArrayList<>();
        help(nums,0,ans,a);
        return ans;
    }
    void help(int[] nums,int i,List<List<Integer>> ans,List<Integer> a){
        if(i==nums.length) {
            ans.add(new ArrayList<>(a));
            return;
        }
        help(nums,i+1,ans,a);
        a.add(nums[i]);
        help(nums,i+1,ans,a);
        a.removeLast();

    }
}