class Solution {
    public ListNode mergeKLists(ListNode[] a) {
        java.util.PriorityQueue<ListNode> b = new java.util.PriorityQueue<>((c, d) -> Integer.compare(c.val, d.val));
        for (ListNode e : a) {
            if (e != null) {
                b.offer(e);
            }
        }
        ListNode f = new ListNode(0);
        ListNode g = f;
        while (!b.isEmpty()) {
            ListNode h = b.poll();
            g.next = h;
            g = g.next;
            if (h.next != null) {
                b.offer(h.next);
            }
        }
        return f.next;
    }
}
