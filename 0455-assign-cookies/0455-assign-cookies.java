class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int c=0;
        int i=0;
        int j=0;
        Arrays.sort(g);
        Arrays.sort(s);
        int il=g.length;
        int jl=s.length;
        while(i<il && j<jl){
            if(s[j]>=g[i]){
                c++;
                i++;
                j++;
            }
            else{
                j++;
            }

        }
        return c;
    }
}