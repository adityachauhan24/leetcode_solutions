class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        help(candidates, target,0,ans, new ArrayList<>());
        return ans;
    }
    void help(int[] candidates, int target,int index,List<List<Integer>> ans,List<Integer> a){
        if(target==0){
            ans.add(new ArrayList<>(a));
            return;
        }
        if (target < 0) {
            return;
        }
        for(int i=index;i<candidates.length;i++){
            a.add(candidates[i]);
            help(candidates,target-candidates[i],i,ans,a);
            a.remove(a.size()-1);
        }
        
    }
}