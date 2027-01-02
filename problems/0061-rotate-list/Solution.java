class Solution {
    public ListNode rotateRight(ListNode h, int k) {
        if (h == null || h.next == null || k == 0) {
            return h;
        }
        int n = 1;
        ListNode t = h;
        while (t.next != null) {
            t = t.next;
            n++;
        }
        k %= n;
        if (k == 0) {
            return h;
        }
        t.next = h;
        int s = n - k;
        ListNode c = t;
        for (int i = 0; i < s; i++) {
            c = c.next;
        }
        ListNode r = c.next;
        c.next = null;
        return r;
    }
}
