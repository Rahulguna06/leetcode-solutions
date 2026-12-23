# 2. Add Two Numbers

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Elementary digit-by-digit addition with dummy head & carry
- **Problem Link:** https://leetcode.com/problems/add-two-numbers/
- **Submission:** [#2222993845](https://leetcode.com/submissions/detail/2222993845/) — Accepted (`1569 / 1569 testcases passed`)
- **Solved At:** Dec 23, 2026 09:37 IST (`2026-12-23T04:07:15Z`)
- **Runtime:** 2 ms (Beats 99.59%)
- **Memory:** 46.07 MB (Beats 35.34%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public ListNode addTwoNumbers(ListNode a, ListNode b) {
        ListNode c = new ListNode(0);
        ListNode d = c;
        int e = 0;
        while (a != null || b != null || e != 0) {
            int f = e;
            if (a != null) {
                f += a.val;
                a = a.next;
            }
            if (b != null) {
                f += b.val;
                b = b.next;
            }
            e = f / 10;
            d.next = new ListNode(f % 10);
            d = d.next;
        }
        return c.next;
    }
}
```

## Explanation

### Approach: Digit-by-Digit Addition with Carry
Because both linked lists store digits in **reverse order** (ones digit at the head), we can add them directly from head to tail just like manual column addition, maintaining a running `carry` and a sentinel (dummy) head node to simplify list construction.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Cursor on first input list `l1` |
| `b` | Cursor on second input list `l2` |
| `c` | Dummy head node `new ListNode(0)` |
| `d` | Tail pointer building the result list |
| `e` | Running carry (`0` or `1`) |
| `f` | Sum of current digits plus carry |

### Step-by-Step Walkthrough
1. Initialize dummy head `c`, tail pointer `d = c`, and carry `e = 0`.
2. Continue looping while `a != null || b != null || e != 0` so unequal lengths and a final carry (e.g., `99 + 1 = 100`) are handled cleanly in one loop.
3. Start `f = e`. If `a` is non-null, add `a.val` and advance `a`. Do the same for `b`.
4. Update `e = f / 10` (new carry) and append `new ListNode(f % 10)` to `d.next`, then advance `d`.
5. Return `c.next` (skipping the dummy node).

### Edge Cases
- **Unequal list lengths**: treated as `0` once the shorter list hits `null`.
- **Final carry overflow** (e.g., `[9,9,9] + [1] = [0,0,0,1]`): kept alive by `e != 0` in the `while` condition.
- **Note:** `ListNode` is provided by the LeetCode runtime.

### Complexity Analysis
- **Time Complexity:** $O(\max(m, n))$ — visits each node in both lists once (plus at most one extra carry node).
- **Space Complexity:** $O(\max(m, n))$ — for the returned linked list ($O(1)$ extra auxiliary space).
