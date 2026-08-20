class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();

        int i=0;
        int j=0;
        int maxlen=0;
        while(j<s.length()){
            if(!set.contains(s.charAt(j))){
                set.add(s.charAt(j));
                j++;
            }
            else{
                int len=j-i;
                maxlen=Math.max(maxlen,len);
                while(s.charAt(i)!=s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;

            }
        }
        int len=j-i;
        return Math.max(maxlen,len);
    }
}