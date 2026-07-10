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
    public int length(ListNode head){
        ListNode temp=head;
        int c=0;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        return c;
    }
    public ListNode rotateRight(ListNode head, int k) {
        int n=length(head);
        if(n==0) return head;
        else k=k%n;
        if(k==0) return head;   
        ListNode slow=head;
        ListNode fast=head;

        for(int i=0;i<k;i++){
            fast=fast.next;
        }
        if(fast==null) return head;
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        ListNode ans=slow.next;
        slow.next=null;
        ListNode temp=ans;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=head;
        return ans;
        
    }
}