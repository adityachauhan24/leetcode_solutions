class Solution {
    public static void generate(int n,int l,int r,String a,List<String> ans){
        if(r==n){
            ans.add(a);
            return;
        }
        if(l<n) generate(n,l+1,r,a+"(",ans);
        if(r<l) generate(n,l,r+1,a+")",ans);
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        generate(n,0,0,"",ans);
        return ans;
    }
}