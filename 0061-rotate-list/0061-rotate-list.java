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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null ) return head;
        ListNode temp=head;
        ListNode ans=null;
        int n=0;
        ListNode tail=null;
        while(temp!=null) {
            tail=temp;
            temp=temp.next;
            n++;
        }
        int nk=k%n;
        if(nk==0) return head;
        temp=head;
        for(int i=0;i<n-nk-1;i++){
            temp=temp.next;
        }
        ListNode newh=temp.next;
        temp.next=null;
        tail.next=head;
        return newh;
    }
}