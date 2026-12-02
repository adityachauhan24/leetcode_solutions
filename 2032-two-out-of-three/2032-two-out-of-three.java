class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashSet<Integer> a1=new HashSet<>();
        HashSet<Integer> a2=new HashSet<>();
        HashSet<Integer> a3=new HashSet<>();
        List<Integer> ans=new ArrayList<>();

        for(int a : nums1) a1.add(a);
        for(int a : nums2) a2.add(a);
        for(int a : nums3) a3.add(a);

        for(int x:a1){
            if(a2.contains(x) || a3.contains(x)){
                ans.add(x);
            }

        }
        for(int x:a2){
            if(a3.contains(x) && !a1.contains(x)){
                ans.add(x);
            }
            
        }
        return ans;
    }
}