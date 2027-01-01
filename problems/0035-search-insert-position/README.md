# 35. Search Insert Position

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Lower-bound binary search
- **Problem Link:** https://leetcode.com/problems/search-insert-position/
- **Submission:** [#2223007762](https://leetcode.com/problems/search-insert-position/submissions/2223007762/) — Accepted (`68 / 68 testcases passed`)
- **Solved At:** Dec 23, 2026 10:00 IST (`2026-12-23T04:30:45Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 44.08 MB (Beats 77.35%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int searchInsert(int[] a, int b) {
        int c = 0;
        int d = a.length - 1;
        while (c <= d) {
            int e = c + (d - c) / 2;
            if (a[e] == b) {
                return e;
            } else if (a[e] < b) {
                c = e + 1;
            } else {
                d = e - 1;
            }
        }
        return c;
    }
}
```

## Explanation

### Approach: Lower-Bound Binary Search
Run standard binary search over `[c, d]`. If target `b` matches `a[e]`, return `e`. Otherwise narrow the interval; when the loop ends with `c > d`, the invariant guarantees every element before `c` is strictly less than `b` and every element from `c` onward is strictly greater than `b`, making `c` the exact insertion index.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input sorted integer array of distinct values (`nums`) |
| `b` | Target value to find or insert (`target`) |
| `c` | Left search boundary (initialized to `0`) and final insertion index |
| `d` | Right search boundary (initialized to `a.length - 1`) |
| `e` | Overflow-safe midpoint index `c + (d - c) / 2` |

### Step-by-Step Walkthrough
1. Initialize `c = 0` and `d = a.length - 1`.
2. While `c <= d`:
   - Compute `e = c + (d - c) / 2`.
   - If `a[e] == b`, return `e`.
   - Else if `a[e] < b`, advance `c = e + 1`.
   - Else retreat `d = e - 1`.
3. Return `c` as the lower-bound insertion position.

### Edge Cases
- **Target smaller than all elements:** `d` drops to `-1` while `c` remains `0`, returning `0`.
- **Target larger than all elements:** `c` advances past the last index to `a.length`, returning `a.length`.
- **Single-element array:** returns `0` if `b <= a[0]`, else `1`.

### Complexity Analysis
- **Time Complexity:** $O(\log n)$ — halves the search range each iteration.
- **Space Complexity:** $O(1)$ — constant scalar variables only.
