# 23. Merge k Sorted Lists

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Min-heap (`PriorityQueue`) k-way merge
- **Problem Link:** https://leetcode.com/problems/merge-k-sorted-lists/
- **Submission:** [#2223003108](https://leetcode.com/problems/merge-k-sorted-lists/submissions/2223003108/) — Accepted (`135 / 135 testcases passed`)
- **Solved At:** Dec 23, 2026 09:53 IST (`2026-12-23T04:23:21Z`)
- **Runtime:** 5 ms (Beats 56.46%)
- **Memory:** 46.35 MB (Beats 44.39%)

## Verbatim Submitted Solution (`Solution.java`)

```java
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
```

## Explanation

### Approach: Min-Heap (`PriorityQueue`) K-Way Merge
Maintain a min-heap holding the current smallest unmerged node from each non-empty linked list. Repeatedly extract the global minimum node, append it to the merged list, and push that node's successor back into the heap.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array of `k` sorted linked list heads (`ListNode[]`) |
| `b` | Min-heap `PriorityQueue<ListNode>` ordered by node value |
| `c`, `d` | Comparator lambda parameters compared via `Integer.compare(c.val, d.val)` |
| `e` | Each list head inspected while seeding the heap |
| `f` | Dummy sentinel head node (`new ListNode(0)`) |
| `g` | Tail pointer tracking the end of the merged list |
| `h` | Smallest node polled from the min-heap in the current iteration |

### Step-by-Step Walkthrough
1. Create min-heap `b` using `Integer.compare(c.val, d.val)` to avoid integer overflow during subtraction.
2. Seed `b` with the head `e` of every non-null list in `a`.
3. Create dummy node `f = new ListNode(0)` and tail pointer `g = f`.
4. While `b` is not empty:
   - Poll the smallest node `h = b.poll()`.
   - Attach `g.next = h` and advance `g = g.next`.
   - If `h.next != null`, push `h.next` into `b`.
5. Return `f.next`.

### Edge Cases
- **Empty input array (`a.length == 0`):** heap stays empty and returns `null`.
- **Array containing `null` lists (e.g., `[null, null]`):** `if (e != null)` skips empty entries so no `NullPointerException` occurs.
- **Extreme node values:** using `Integer.compare(c.val, d.val)` prevents signed 32-bit overflow.

### Complexity Analysis
- **Time Complexity:** $O(N \log k)$ — each of the $N$ total nodes is offered and polled once from a heap of size at most $k$.
- **Space Complexity:** $O(k)$ — the min-heap stores at most one frontier node per input list.
