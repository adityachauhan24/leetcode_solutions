
class Solution {
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> st= new Stack<>();
        ListNode temp=head;
        while(temp!=null){
            if(st.size()==0 || st.peek().val >= temp.val){
                st.push(temp);
            }else{
                while(st.size()>0 && st.peek().val < temp.val){
                    st.pop();
                }
                st.push(temp);
            }
            temp=temp.next;
        }
        
        while(st.size()!=0){
            ListNode a=st.pop();
            a.next=temp;
            temp=a;
        }

        return temp;
    }
}