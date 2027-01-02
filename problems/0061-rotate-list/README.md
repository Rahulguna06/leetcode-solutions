# 61. Rotate List

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Close the list into a ring, advance `n - (k % n)` steps from the tail, and break the cycle
- **Problem Link:** https://leetcode.com/problems/rotate-list/
- **Submission:** [#2226687734](https://leetcode.com/problems/rotate-list/submissions/2226687734/) — Accepted (`232 / 232 testcases passed`)
- **Solved At:** Dec 28, 2026 19:35
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.92 MB (Beats 22.76%)

## Verbatim Submitted Solution (`Solution.java`)

```java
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
```

## Explanation

### Approach: Circular List Re-linking

First find the list length `n` and tail node `t`. Reduce `k` modulo `n`; if `k == 0`, return the original head unchanged. Otherwise connect `t.next = h` to form a cycle, advance `s = n - k` steps from `t` to reach the new tail `c`, let `r = c.next` be the new head, cut `c.next = null`, and return `r`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `h` | Original head of the linked list |
| `k` | Rotation count (reduced modulo `n`) |
| `n` | Total number of nodes in the list |
| `t` | Tail node of the original list |
| `s` | Steps from `t` to the new tail (`n - k`) |
| `c` | Cursor stopping at the new tail node |
| `i` | Loop counter |
| `r` | New head node after rotation |

### Step-by-Step Walkthrough

For `h = [1, 2, 3, 4, 5], k = 2`:

- `n = 5`, `t` at node `5`, `k = 2 % 5 = 2`.
- Link `5 -> 1`. `s = 5 - 2 = 3`.
- Advance `c` three steps from `5`: `5 -> 1 -> 2 -> 3`.
- `r = c.next` (node `4`), set `3.next = null`, return `[4, 5, 1, 2, 3]`.

### Edge Cases

- Empty list, single node, or `k == 0`: returns `h` immediately.
- `k` is a multiple of `n`: `k %= n` becomes `0`, returning `h` without modifying links.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — traverses the list to find its length, then advances at most `n - 1` steps.
- **Space Complexity:** $O(1)$ — modifies pointers in place.
