class Solution {
    public ListNode swapPairs(ListNode a) {
        ListNode b = new ListNode(0, a);
        ListNode c = b;
        while (c.next != null && c.next.next != null) {
            ListNode d = c.next;
            ListNode e = d.next;
            d.next = e.next;
            e.next = d;
            c.next = e;
            c = d;
        }
        return b.next;
    }
}
