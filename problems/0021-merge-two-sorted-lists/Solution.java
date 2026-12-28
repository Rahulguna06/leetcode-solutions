class Solution {
    public ListNode mergeTwoLists(ListNode a, ListNode b) {
        ListNode c = new ListNode(0);
        ListNode d = c;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                d.next = a;
                a = a.next;
            } else {
                d.next = b;
                b = b.next;
            }
            d = d.next;
        }
        d.next = (a != null) ? a : b;
        return c.next;
    }
}
