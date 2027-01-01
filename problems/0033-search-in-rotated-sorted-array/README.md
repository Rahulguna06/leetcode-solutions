# 33. Search in Rotated Sorted Array

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Modified binary search identifying sorted half
- **Problem Link:** https://leetcode.com/problems/search-in-rotated-sorted-array/
- **Submission:** [#2223007097](https://leetcode.com/problems/search-in-rotated-sorted-array/submissions/2223007097/) — Accepted (`198 / 198 testcases passed`)
- **Solved At:** Dec 23, 2026 09:59 IST (`2026-12-23T04:29:43Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.48 MB (Beats 24.90%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int search(int[] a, int b) {
        int c = 0;
        int d = a.length - 1;
        while (c <= d) {
            int e = c + (d - c) / 2;
            if (a[e] == b) {
                return e;
            }
            if (a[c] <= a[e]) {
                if (a[c] <= b && b < a[e]) {
                    d = e - 1;
                } else {
                    c = e + 1;
                }
            } else {
                if (a[e] < b && b <= a[d]) {
                    c = e + 1;
                } else {
                    d = e - 1;
                }
            }
        }
        return -1;
    }
}
```

## Explanation

### Approach: Modified Binary Search Identifying Sorted Half
At every binary search step, at least one half of `[c, d]` around midpoint `e` is guaranteed to be strictly sorted. Compare `a[c]` with `a[e]` to identify whether the left half `[c, e]` or right half `[e, d]` is sorted, check if target `b` lies within the sorted half's bounds, and discard the other half in $O(1)$ per step.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input rotated sorted integer array (`nums`) of distinct values |
| `b` | Target value to find (`target`) |
| `c` | Left search boundary (initialized to `0`) |
| `d` | Right search boundary (initialized to `a.length - 1`) |
| `e` | Overflow-safe midpoint index `c + (d - c) / 2` |

### Step-by-Step Walkthrough
1. Initialize `c = 0` and `d = a.length - 1`.
2. While `c <= d`:
   - Compute midpoint `e = c + (d - c) / 2`.
   - If `a[e] == b`, return `e`.
   - If `a[c] <= a[e]`, the left half `[c, e]` is sorted:
     - If `a[c] <= b && b < a[e]`, narrow right bound `d = e - 1`.
     - Else narrow left bound `c = e + 1`.
   - Else the right half `[e, d]` is sorted:
     - If `a[e] < b && b <= a[d]`, narrow left bound `c = e + 1`.
     - Else narrow right bound `d = e - 1`.
3. If the loop terminates without a match, return `-1`.

### Edge Cases
- **Unrotated array:** `a[c] <= a[e]` holds at every step, behaving like standard binary search.
- **Two-element rotated array (e.g., `[3, 1]`):** `e == c`, so `a[c] <= a[e]` is true due to `<=`, correctly keeping the right half when searching for `1`.
- **Single-element array or target absent:** checks the single element and returns `0` or `-1`.

### Complexity Analysis
- **Time Complexity:** $O(\log n)$ — halves the search interval on every iteration.
- **Space Complexity:** $O(1)$ — iterative search using only scalar indices.
