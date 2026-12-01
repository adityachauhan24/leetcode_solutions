class Solution {
    public int countKDifference(int[] nums, int k) {
        HashMap<Integer,Integer> map =new HashMap<>();
        int c=0;
        for(int x : nums) {
            c+= map.getOrDefault(x-k, 0);
            c+= map.getOrDefault(x+k, 0);
            map.put(x,map.getOrDefault(x, 0)+1);
        }

        return c;
    }
}