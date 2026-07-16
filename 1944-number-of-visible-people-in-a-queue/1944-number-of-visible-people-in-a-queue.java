class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer> st=new Stack<>();
        int n=heights.length;
        int[] arr=new int[n];
        st.push(heights[n-1]);
        arr[n-1]=0;

        for(int i=n-2;i>=0;i--){
            int c=0;
            while(st.size()>0 && st.peek()<=heights[i]){
                st.pop();
                c++;
            }
            if(st.size()!=0) c++;
            st.push(heights[i]);
            arr[i]=c;
        }
        return arr;
    }
}