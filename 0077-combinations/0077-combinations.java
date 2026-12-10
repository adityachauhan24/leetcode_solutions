class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        help(n,k,1,new ArrayList<>(),ans);
        return ans;
    }
    void help(int n, int k,int start,ArrayList<Integer> a,List<List<Integer>> ans){
        if(a.size()==k) {
            ans.add(new ArrayList<>(a));
            return;
        }
        for(int i=start;i<=n;i++){
            a.add(i);
            help(n,k,i+1,a,ans);
            a.remove(a.size()-1);
        }
    }
}