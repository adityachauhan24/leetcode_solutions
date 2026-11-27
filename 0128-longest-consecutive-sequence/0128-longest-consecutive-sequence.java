class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> ans=new HashSet<>();
        for(int i : nums){
            ans.add(i);
        }
        int best=0;
        int length=0;
        for(int x : ans){
            if(!ans.contains(x-1)){
                length=1;
                while(ans.contains(x+length)){
                    length++;
                }
            }
            best=Math.max(length,best);
        }
        return best;
    }
}