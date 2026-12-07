class Solution {
    public String makeFancyString(String x) {
        StringBuilder s=new StringBuilder();
        for(char ch:x.toCharArray()){
            int len=s.length();
            if(len>=2 && s.charAt(len-1)==ch &&s.charAt(len-2)==ch){
                continue;
            }
            s.append(ch);
        }
        return s.toString();

    }
}