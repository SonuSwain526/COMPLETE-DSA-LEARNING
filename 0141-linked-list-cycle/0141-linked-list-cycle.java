/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        List<ListNode> ls = new ArrayList<>();

        ListNode x = head;
        while (x != null) {
            if (ls.contains(x)) return true;
            ls.add(x);
            x = x.next;
        }
        return false;
    }
}