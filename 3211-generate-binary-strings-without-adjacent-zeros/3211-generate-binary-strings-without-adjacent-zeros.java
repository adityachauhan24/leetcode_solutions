class Solution {
    public List<String> validStrings(int n) {
        List<String> ans=new ArrayList<String>();
        help(n,ans,"");
        return ans;
    }
    void help(int n,List<String> ans,String a){
        if(a.length()==n){
            ans.add(a);
            return;
        }
        if(a.length()==0 || a.charAt(a.length()-1)=='1'){
            help(n,ans,a+"0");
            help(n,ans,a+"1");
        }else{
            help(n,ans,a+"1");
        }

    }
}