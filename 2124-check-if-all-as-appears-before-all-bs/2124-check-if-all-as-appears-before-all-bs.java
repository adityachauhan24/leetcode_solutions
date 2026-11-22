class Solution {
    public boolean checkString(String s) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        String x = new String(arr);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=x.charAt(i)){
                return false;
            }
        }
        return true;
    }
}