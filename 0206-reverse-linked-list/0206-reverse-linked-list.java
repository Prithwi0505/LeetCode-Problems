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
    public ListNode reverseList1(ListNode head) {
        ListNode mechanic = head;
        ListNode helper = null;
        while (mechanic != null){
            ListNode temp = mechanic.next;
            mechanic.next = helper;
            helper = mechanic;
            mechanic = temp;
        }
        return helper;
    }
    public ListNode reverseList(ListNode head){
        ListNode mech = head;
        ListNode helper = null;
        while(mech != null){
            ListNode temp = mech.next;
            mech.next = helper;
            helper = mech;
            mech  = temp;
        }
        head = helper;
        return head;
    }
}