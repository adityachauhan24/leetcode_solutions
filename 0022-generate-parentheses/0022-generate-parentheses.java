class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<String>();
        help(n,0,0,"",ans);
        return ans;
    }
    void help(int n,int left,int right,String a,List<String> ans){
        if(a.length()==2*n){
            ans.add(a);
        }
        if(left<n) help(n,left+1,right,a+"(",ans);
        if(right<left) help(n,left,right+1,a+")",ans);
    }
}