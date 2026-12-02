class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> a=new PriorityQueue<>(Collections.reverseOrder());
        for(int x:stones){
            a.add(x);
        }
        while(a.size()>1){
            int b=a.poll();
            int c=a.poll();
            a.add(b-c);
        }
        return a.peek();

    }
}