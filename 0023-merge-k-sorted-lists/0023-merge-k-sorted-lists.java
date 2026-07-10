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
    public ListNode merge(ListNode h1 ,ListNode h2){
        ListNode t1=h1;
        ListNode t2=h2;
        ListNode ans=new ListNode(-1);
        ListNode a= ans;
        while(t1!=null && t2!=null){
            if(t1.val<t2.val){
                a.next=t1;
                t1=t1.next;
            }else{
                a.next=t2;
                t2=t2.next;
            }
            a=a.next;
        }
        while(t1!=null){
            a.next=t1;
            t1=t1.next;
            a=a.next;
        }
        while(t2!=null){
            a.next=t2;
            t2=t2.next;
            a=a.next;
        }
        return ans.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {

        if(lists.length ==0) return null;
        if(lists.length ==1) return lists[0];
        ArrayList<ListNode> list1=new ArrayList<>();
        ArrayList<ListNode> list2=new ArrayList<>();

        for(int i=0;i<lists.length;i++){
            list1.add(lists[i]);
        }

        while(list1.size()+list2.size()!=1){
            while(list1.size()>1){
                ListNode a=list1.remove(list1.size()-1);
                ListNode b=list1.remove(list1.size()-1);
                ListNode c=merge(a,b);
                list2.add(c);
            }
            if(list1.size()==1) list2.add(list1.remove(0));
            if(list2.size()==1) break;

            while(list2.size()>1){
                ListNode a=list2.remove(list2.size()-1);
                ListNode b=list2.remove(list2.size()-1);
                ListNode c=merge(a,b);
                list1.add(c);                
            }
            if(list2.size()==1) list1.add(list2.remove(0));
        }

        if(list1.size()==1) return list1.get(0);
        else return list2.get(0);
        
    }
}