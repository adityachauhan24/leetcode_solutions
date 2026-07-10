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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null || head.next == null) return head;
        ListNode dummy=new ListNode(-1);
        ListNode a=dummy;
        ListNode tempi=head;
        ListNode tempj;
        while(tempi!=null){
            boolean duplicate = false;
            tempj=tempi.next;
            while( tempj != null && tempi.val==tempj.val){
                tempj=tempj.next;
                duplicate=true;
            }
              
            
            if(duplicate!=true){
                a.next=tempi;
                a=a.next;
            }
            tempi=tempj;
            
            
        }
        a.next=null;
        return dummy.next;
    }
}