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
    public ListNode deleteMiddle(ListNode head) {
        int i = 0;
        ListNode current = head;
        ListNode middle = head;
        ListNode last = null;
        while (current.next != null) {
            // Updates
            if (i % 2 == 0) {
                last = middle;
                middle = middle.next;
            }
            current = current.next;
            ++i;
        }
        if (last == null) {
            return null;
        }
        last.next = middle.next;
        return head;
    }
}
