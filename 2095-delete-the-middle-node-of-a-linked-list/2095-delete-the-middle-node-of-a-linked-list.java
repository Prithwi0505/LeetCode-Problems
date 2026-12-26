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
    public ListNode deleteMiddle1(ListNode head) {
        //finding mid then chnaging the next pointer; 2-pass approach
        if(head.next == null) return null;
        ListNode cur = head;
        int size = 1;
        while(cur.next != null){
            cur = cur.next;
            size++;
        }
        int mid = size / 2;

        ListNode a = head;
        for(int i = 1; i < mid; i++){
            a = a.next;
        }
        a.next = a.next.next;
        return head;
    }
    public ListNode deleteMiddle(ListNode head){
        if(head==null || head.next==null) return null;
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;
        while(fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = slow.next;
        return head;
    }
}