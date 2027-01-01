# 19. Remove Nth Node From End of List

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** One-pass fast/slow two pointers with dummy head
- **Problem Link:** https://leetcode.com/problems/remove-nth-node-from-end-of-list/
- **Submission:** [#2223000484](https://leetcode.com/problems/remove-nth-node-from-end-of-list/submissions/2223000484/) — Accepted (`208 / 208 testcases passed`)
- **Solved At:** Dec 23, 2026 09:49 IST (`2026-12-23T04:19:01Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.92 MB (Beats 51.62%)

## Verbatim Submitted Solution (`Solution.java`)

```java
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
```

## Explanation

### Approach: One-Pass Fast/Slow Two Pointers with Dummy Head
Prepend a dummy sentinel node `c` before `a` so removing the head node follows the exact same pointer-relinking logic as removing any interior or tail node. Advance fast pointer `d` by `b + 1` steps ahead of slow pointer `e`, then move both pointers together until `d` reaches `null`. At that point `e` sits directly before the node to remove, so `e.next = e.next.next` deletes it in one pass.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Head of the input singly linked list (`head`) |
| `b` | 1-indexed position from the end to remove (`n`) |
| `c` | Dummy sentinel node before `a` (`new ListNode(0, a)`) |
| `d` | Fast pointer initialized at `c` and moved `b + 1` steps ahead |
| `e` | Slow pointer initialized at `c`, stopping at the predecessor of the removed node |
| `f` | Loop counter advancing `d` from `0` to `b` inclusive |

### Step-by-Step Walkthrough
1. Create dummy node `c = new ListNode(0, a)` and initialize `d = c`, `e = c`.
2. Advance `d` forward `b + 1` times (`for (int f = 0; f <= b; f++)`) to create a gap of `b + 1` nodes between `e` and `d`.
3. While `d != null`, advance both `d = d.next` and `e = e.next`.
4. Unlink the target node via `e.next = e.next.next`.
5. Return `c.next` as the updated list head.

### Edge Cases
- **Removing the head node (`b == length`):** `d` reaches `null` immediately after the initial loop, leaving `e` at dummy node `c`, so `c.next` advances past the original head.
- **Single-node list (`[1]`, `b = 1`):** `e` remains at `c` and `e.next = e.next.next` sets `c.next = null`, returning an empty list.
- **Removing the tail node (`b = 1`):** `e` stops at the second-to-last node and sets `e.next = null`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single traversal across the list of length $n$.
- **Space Complexity:** $O(1)$ auxiliary — only a constant number of node references are allocated.
