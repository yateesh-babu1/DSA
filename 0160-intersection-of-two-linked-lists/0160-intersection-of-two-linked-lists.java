/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode t1=headA;
        ListNode t2=headB;
        HashSet<ListNode>hs=new HashSet<>();
        while(t1!=null){
            hs.add(t1);
            t1=t1.next;
        }
        while(t2!=null){
            if(hs.contains(t2)){
                return t2;
            }
            t2=t2.next;
        }
        return null;
    }
}