class Solution {
    public ListNode reverseKGroup(ListNode a, int b) {
        ListNode c = new ListNode(0, a);
        ListNode d = c;
        while (true) {
            ListNode e = d;
            for (int f = 0; f < b && e != null; f++) {
                e = e.next;
            }
            if (e == null) {
                break;
            }
            ListNode g = e.next;
            ListNode h = g;
            ListNode i = d.next;
            while (i != g) {
                ListNode j = i.next;
                i.next = h;
                h = i;
                i = j;
            }
            ListNode k = d.next;
            d.next = e;
            d = k;
        }
        return c.next;
    }
}
