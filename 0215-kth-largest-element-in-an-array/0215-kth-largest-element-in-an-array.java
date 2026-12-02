class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> ans=new PriorityQueue<>();
        for(int i : nums){
            ans.add(i);
            if(ans.size()>k){
                ans.poll();
            }
        }
        return ans.peek();
    }
}