class Solution {
    public ListNode removeNthFromEnd(ListNode a, int b) {
        ListNode c = new ListNode(0, a);
        ListNode d = c;
        ListNode e = c;
        for (int f = 0; f <= b; f++) {
            d = d.next;
        }
        while (d != null) {
            d = d.next;
            e = e.next;
        }
        e.next = e.next.next;
        return c.next;
    }
}
