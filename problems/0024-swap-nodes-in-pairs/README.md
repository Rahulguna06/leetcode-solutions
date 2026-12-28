# 24. Swap Nodes in Pairs

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Iterative dummy-head pointer rewiring
- **Problem Link:** https://leetcode.com/problems/swap-nodes-in-pairs/
- **Submission:** [#2223003418](https://leetcode.com/problems/swap-nodes-in-pairs/submissions/2223003418/) — Accepted (`55 / 55 testcases passed`)
- **Solved At:** Dec 23, 2026 09:53 IST (`2026-12-23T04:23:50Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.59 MB (Beats 43.24%)

## Verbatim Submitted Solution (`Solution.java`)

```java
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
```

## Explanation

### Approach: Iterative Dummy-Head Pointer Rewiring
Place a dummy sentinel node `b` before the head `a` so every adjacent pair can be swapped uniformly without changing node values. Advance a predecessor pointer `c` two nodes at a time after rewiring each pair.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Head of the input linked list (`head`) |
| `b` | Dummy sentinel node pointing to `a` (`new ListNode(0, a)`) |
| `c` | Predecessor node immediately before the pair being swapped |
| `d` | First node of the current pair (`c.next`) |
| `e` | Second node of the current pair (`d.next`) |

### Step-by-Step Walkthrough
1. Create dummy node `b = new ListNode(0, a)` and initialize predecessor pointer `c = b`.
2. While at least two nodes remain after `c` (`c.next != null && c.next.next != null`):
   - Label the pair `d = c.next` and `e = d.next`.
   - Rewire `d.next = e.next` (connect first node to the remainder after the pair).
   - Rewire `e.next = d` (point second node back to first node).
   - Rewire `c.next = e` (connect predecessor to new pair front).
   - Advance `c = d` (now the tail of the swapped pair, ready for the next pair).
3. Return `b.next` (the new head of the list).

### Edge Cases
- **Empty list (`a == null`):** loop condition fails immediately; returns `null`.
- **Single node list:** `c.next.next == null`; node stays untouched and is returned as-is.
- **Odd length list:** the final unpaired node remains in place at the tail.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — visits each node once in pairs with constant pointer updates.
- **Space Complexity:** $O(1)$ — modifies links in place using only a dummy node and pointer variables.
