class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(
            (a,b)->{
                int diffa=Math.abs(a-x);
                int diffb=Math.abs(b-x);
                if(diffa==diffb) return Integer.compare(b,a);
                return Integer.compare(diffb,diffa);
            }
        );
        List<Integer> ans=new ArrayList<>();
        for(int i:arr){
            pq.add(i);
            if(pq.size()>k){
                pq.poll();
            }
        }
        while(pq.size()>0){
            ans.add(pq.poll());
        }
        Collections.sort(ans);
        return ans;

    }
}