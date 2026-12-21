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
        if(head== null || head.next==null) return head;
        ListNode temp=head;
        ListNode st=head;
        ListNode end=head;
        ListNode org=head;
        int c=1;
        while(temp.next!=null){
            temp=temp.next;
            c++;
        }
        for(int i=1;i<k;i++){
            st=st.next;
        }
           int first=st.val;
        int l_k=c-k+1;
        if(k==l_k) return head;
        for(int i=1;i<l_k;i++){
            end=end.next;
        }
           int last=end.val;
        for(int i=1;i<=c;i++){
            if(i==k){
                org.val=last;
            }
            if(i==l_k){
                org.val=first;
            }
            
            org=org.next;
        }
        return head;
    }
}