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
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode oddH = head;
        ListNode evenH = head.next;
        ListNode conn = evenH;
        ListNode curr = evenH.next;
        int c = 1;
        while(curr != null){
            if(c == 1){
                oddH.next = curr;
                oddH = oddH.next;
                c++;
            }
            else if(c == 2){
                evenH.next = curr;
                evenH = evenH.next;
                c--;
            }
            curr = curr.next;
        }
        evenH.next = null;
        oddH.next = conn;
        return head;
    }
}