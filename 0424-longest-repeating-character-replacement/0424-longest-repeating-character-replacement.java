class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();

        int start = 0;
        int maxFreq = 0;
        int max = 0;

        for (int end = 0; end < s.length(); end++) {
            char ch=s.charAt(end);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxFreq=Math.max(maxFreq,map.get(ch));

            while( (end-start)+1 -maxFreq> k){

                map.put(s.charAt(start),map.get(s.charAt(start))-1);

                if(map.get(s.charAt(start))==0){
                    map.remove(s.charAt(start));
                }
                start++;

            }
            
            max= Math.max(max, (end - start) + 1);
            
        }

        return max;


    }
}