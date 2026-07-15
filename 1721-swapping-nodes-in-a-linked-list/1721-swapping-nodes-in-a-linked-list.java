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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode i=head;
        for(int q=1;q<k;q++){
            i=i.next;
        }
        ListNode a=i;
        ListNode j=head;
        
        while(a.next!=null){
            a=a.next;
            j=j.next;
        }
        int temp=i.val;
        i.val=j.val;
        j.val=temp;
        return head;
    }
}