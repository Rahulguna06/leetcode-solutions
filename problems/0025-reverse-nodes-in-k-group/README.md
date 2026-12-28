# 25. Reverse Nodes in k-Group

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Iterative in-place k-node group reversal with dummy head
- **Problem Link:** https://leetcode.com/problems/reverse-nodes-in-k-group/
- **Submission:** [#2223003917](https://leetcode.com/problems/reverse-nodes-in-k-group/submissions/2223003917/) — Accepted (`62 / 62 testcases passed`)
- **Solved At:** Dec 23, 2026 09:54 IST (`2026-12-23T04:24:37Z`)
- **Runtime:** 1 ms (Beats 43.43%)
- **Memory:** 45.91 MB (Beats 32.67%)

## Verbatim Submitted Solution (`Solution.java`)

```java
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
```

## Explanation

### Approach: Iterative In-Place k-Node Group Reversal with Dummy Head
Use a sentinel dummy node `c` before the list head. For each iteration, look ahead `b` nodes to verify a full group exists before reversing anything. Reverse the group's internal pointers in place so its former head connects directly to the first node of the next group `g`, then advance the group predecessor `d` to the new group tail.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Head of the input linked list (`head`) |
| `b` | Group size `k` |
| `c` | Dummy sentinel head node pointing to `a` |
| `d` | Predecessor node immediately before the current group |
| `e` | `b`-th node of the current group (new group head after reversal) |
| `f` | Loop counter advancing `e` by `b` steps |
| `g` | First node of the following group (`e.next`) |
| `h` | Previous pointer during reversal (initialized to `g` so old head links to `g`) |
| `i` | Current node being reversed (starts at `d.next`) |
| `j` | Saved next node `i.next` before pointer reversal |
| `k` | Original first node of the group (`d.next`), which becomes the tail after reversal |

### Step-by-Step Walkthrough
1. Create dummy node `c = new ListNode(0, a)` and set `d = c`.
2. Repeat in `while (true)`:
   - Start `e = d` and advance `e` up to `b` times using counter `f`.
   - If `e == null`, fewer than `b` nodes remain — `break` without modifying the trailing nodes.
   - Record `g = e.next` (node right after the current group).
   - Reverse nodes `d.next` through `e` in place by initializing `h = g` and `i = d.next`, repeatedly saving `j = i.next`, setting `i.next = h`, shifting `h = i`, `i = j` until `i == g`.
   - Save old group head `k = d.next`, connect `d.next = e` (new group head), and advance `d = k` (new group tail).
3. Return `c.next`.

### Edge Cases
- **Trailing nodes fewer than `k`:** look-ahead hits `e == null` and breaks, preserving remaining nodes in original order.
- **`k == 1`:** each single-node group reverses to itself and advances cleanly.
- **List length is an exact multiple of `k`:** `g` is `null` for the final group, so the final reversed tail properly terminates with `next = null`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — each node is visited at most twice (once during look-ahead, once during reversal).
- **Space Complexity:** $O(1)$ — performs all reversals in place using only constant pointer variables.
