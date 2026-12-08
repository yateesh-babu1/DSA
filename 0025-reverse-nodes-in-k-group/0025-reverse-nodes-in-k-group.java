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
    public ListNode reverseKGroup(ListNode head, int k) {
        Stack<ListNode>st=new Stack<>();
        if(head==null || k==1 || head.next==null) return head;
        ListNode x=null;
        ListNode y=head;
        ListNode temp=head;
        while(temp!=null){
            for(int i=1;i<=k;i++){
                if(temp==null){
                    x.next=y;
                    return head;
                }
                st.push(temp);
                temp=temp.next;
            }
            while(!st.isEmpty()){
                ListNode curr =st.pop();
                if(x==null){
                    head=curr;
                }
                else{
                    x.next=curr;
                }
                x=curr;
            }
            x.next=temp;
            y=temp;
        }
        return head;
    }
}