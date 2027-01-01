# 34. Find First and Last Position of Element in Sorted Array

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Dual binary search (leftmost & rightmost occurrence)
- **Problem Link:** https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
- **Submission:** [#2223007517](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/submissions/2223007517/) — Accepted (`88 / 88 testcases passed`)
- **Solved At:** Dec 23, 2026 10:00 IST (`2026-12-23T04:30:23Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 47.55 MB (Beats 67.55%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int[] searchRange(int[] a, int b) {
        int c = find(a, b, true);
        if (c == -1) {
            return new int[]{-1, -1};
        }
        return new int[]{c, find(a, b, false)};
    }

    private int find(int[] a, int b, boolean c) {
        int d = 0;
        int e = a.length - 1;
        int f = -1;
        while (d <= e) {
            int g = d + (e - d) / 2;
            if (a[g] == b) {
                f = g;
                if (c) {
                    e = g - 1;
                } else {
                    d = g + 1;
                }
            } else if (a[g] < b) {
                d = g + 1;
            } else {
                e = g - 1;
            }
        }
        return f;
    }
}
```

## Explanation

### Approach: Dual Binary Search (Leftmost & Rightmost Occurrence)
Reuse a single biased binary search helper `find(a, b, c)`. When `a[g] == b`, store `g` in `f` and keep searching left (`e = g - 1`) if `c` is `true`, or keep searching right (`d = g + 1`) if `c` is `false`. Short-circuit immediately returning `[-1, -1]` if the leftmost search fails to find `b`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input non-decreasing integer array (`nums`) |
| `b` | Target value to search for (`target`) |
| `c` | Leftmost index of `b` in `searchRange`; direction flag (`true` = leftmost, `false` = rightmost) in `find` |
| `d` | Left search boundary (initialized to `0`) in `find` |
| `e` | Right search boundary (initialized to `a.length - 1`) in `find` |
| `f` | Best matching index recorded so far (initialized to `-1`) in `find` |
| `g` | Overflow-safe midpoint index `d + (e - d) / 2` in `find` |

### Step-by-Step Walkthrough
1. Call `c = find(a, b, true)` to locate the leftmost occurrence of `b`.
2. If `c == -1`, `b` is absent; return `new int[]{-1, -1}` immediately.
3. Call `find(a, b, false)` to locate the rightmost occurrence and return `[c, rightmost]`.
4. Inside `find`, run standard binary search while `d <= e`:
   - Compute `g = d + (e - d) / 2`.
   - If `a[g] == b`, record `f = g` and bias left (`e = g - 1`) or right (`d = g + 1`).
   - Else if `a[g] < b`, advance `d = g + 1`; else retreat `e = g - 1`.
5. Return `f`.

### Edge Cases
- **Empty array (`[]`):** `e = -1`, loop skipped, returns `[-1, -1]`.
- **Target absent:** early exit skips the second binary search and returns `[-1, -1]`.
- **All elements equal to target:** first call converges to index `0`, second call converges to `a.length - 1`.

### Complexity Analysis
- **Time Complexity:** $O(\log n)$ — at most two binary searches over $n$ elements.
- **Space Complexity:** $O(1)$ — constant scalar variables only.
