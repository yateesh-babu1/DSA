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
    public boolean isPalindrome(ListNode head) {
        ArrayList<ListNode>arr=new ArrayList<>();
        while(head!=null){
            arr.add(head);
            head=head.next;
        }
        int i=0;
        int j=arr.size()-1;
        while(i<=j){
            if(arr.get(i).val==arr.get(j).val){
                i++;
                j--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}