# 21. Merge Two Sorted Lists

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Iterative dummy-head two-pointer merge
- **Problem Link:** https://leetcode.com/problems/merge-two-sorted-lists/
- **Submission:** [#2223002277](https://leetcode.com/problems/merge-two-sorted-lists/submissions/2223002277/) — Accepted (`208 / 208 testcases passed`)
- **Solved At:** Dec 23, 2026 09:51 IST (`2026-12-23T04:21:58Z`)
- **Runtime:** 1 ms (Beats 21.91%)
- **Memory:** 43.65 MB (Beats 69.65%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public ListNode mergeTwoLists(ListNode a, ListNode b) {
        ListNode c = new ListNode(0);
        ListNode d = c;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                d.next = a;
                a = a.next;
            } else {
                d.next = b;
                b = b.next;
            }
            d = d.next;
        }
        d.next = (a != null) ? a : b;
        return c.next;
    }
}
```

## Explanation

### Approach: Iterative Dummy-Head Two-Pointer Merge
Use a sentinel dummy node `c` to avoid special-casing the head of the merged list. Repeatedly attach the smaller front node from list `a` or list `b` to the tail pointer `d`, then splice whichever list still has remaining nodes.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Current head pointer of the first sorted linked list (`list1`) |
| `b` | Current head pointer of the second sorted linked list (`list2`) |
| `c` | Dummy sentinel head node (`new ListNode(0)`) |
| `d` | Tail pointer tracking the end of the merged list being built |

### Step-by-Step Walkthrough
1. Create sentinel node `c = new ListNode(0)` and set tail pointer `d = c`.
2. While both `a != null` and `b != null`:
   - If `a.val <= b.val`, link `d.next = a` and advance `a = a.next`.
   - Otherwise, link `d.next = b` and advance `b = b.next`.
   - Advance `d = d.next`.
3. When either list is exhausted, attach the remaining tail of the non-empty list via `d.next = (a != null) ? a : b`.
4. Return `c.next` (the true head after the dummy node).

### Edge Cases
- **Both lists empty (`a == null && b == null`):** loop skips, `d.next = null`, returns `null`.
- **One list empty:** loop skips and `d.next` attaches the entire non-empty list directly.
- **Equal values:** `a.val <= b.val` keeps relative order stable by taking from `a` first.

### Complexity Analysis
- **Time Complexity:** $O(m + n)$ — each node from both lists is visited and linked at most once.
- **Space Complexity:** $O(1)$ — reuses existing list nodes with only one dummy node and pointer variables.
