/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode d1=new ListNode(-1);
        ListNode d2=new ListNode(-1);
        ListNode t1=d1;
        ListNode t2=d2;
        ListNode t=head;
        while(t!=null){
            t1.next=t;
            t=t.next;
            t1=t1.next;

            t2.next=t;
            if(t!=null) t=t.next;
            t2=t2.next;
        }
        t1.next=null;
        ListNode a1=d1.next;
        ListNode a2=d2.next;
        ListNode ans=new ListNode(-1);
        ListNode a=ans;
        while(a1!=null && a2!=null){
            a.next=a2;
            a=a.next;
            a2=a2.next;

            a.next=a1;
            a=a.next;
            a1=a1.next;
        }
        
        
        a.next=a1;
        
        return ans.next;

    }
}