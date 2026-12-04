class MedianFinder {
    PriorityQueue<Integer> minheap=new PriorityQueue<>(); 
    PriorityQueue<Integer> maxheap=new PriorityQueue<>(Collections.reverseOrder());
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(maxheap.size()==0) maxheap.add(num);
        else{
            if(num>maxheap.peek()) minheap.add(num);
            else maxheap.add(num);
        }
        if(maxheap.size()==minheap.size()+2) minheap.add(maxheap.poll());
        if(maxheap.size()+2==minheap.size()) maxheap.add(minheap.poll());
    }
    
    public double findMedian() {
        if(maxheap.size()>minheap.size()) return maxheap.peek();
        else if(maxheap.size()<minheap.size()) return minheap.peek();
        else return (maxheap.peek()+minheap.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */