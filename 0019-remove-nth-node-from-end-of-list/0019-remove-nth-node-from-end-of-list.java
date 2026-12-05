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
    public ListNode removeNthFromEnd(ListNode head, int n) {
          if(head==null){
            return head;
        }
        if(head.next==null){
            head=null;
            return head;
        }
        int c=0;
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            temp=temp.next;
            c++;
        }
        temp=head;
        int pos=c-n+1;
        if(pos==1){
            head=head.next;
            return head;
        }
        for(int i=1;i<pos;i++){
            prev=temp;
            temp=temp.next;
        }
        prev.next=temp.next;
       // temp=temp.next;
        return head;
    }
}