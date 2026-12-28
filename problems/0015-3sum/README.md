# 15. 3Sum

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sort + fixed anchor with duplicate-skipping two pointers
- **Problem Link:** https://leetcode.com/problems/3sum/
- **Submission:** [#2222999179](https://leetcode.com/problems/3sum/submissions/2222999179/) — Accepted (`316 / 316 testcases passed`)
- **Solved At:** Dec 23, 2026 09:46 IST (`2026-12-23T04:16:51Z`)
- **Runtime:** 31 ms (Beats 84.74%)
- **Memory:** 58.77 MB (Beats 41.33%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> threeSum(int[] a) {
        java.util.Arrays.sort(a);
        List<List<Integer>> b = new java.util.ArrayList<>();
        for (int c = 0; c < a.length - 2; c++) {
            if (a[c] > 0) {
                break;
            }
            if (c > 0 && a[c] == a[c - 1]) {
                continue;
            }
            int d = c + 1;
            int e = a.length - 1;
            while (d < e) {
                int f = a[c] + a[d] + a[e];
                if (f == 0) {
                    b.add(java.util.Arrays.asList(a[c], a[d], a[e]));
                    while (d < e && a[d] == a[d + 1]) {
                        d++;
                    }
                    while (d < e && a[e] == a[e - 1]) {
                        e--;
                    }
                    d++;
                    e--;
                } else if (f < 0) {
                    d++;
                } else {
                    e--;
                }
            }
        }
        return b;
    }
}
```

## Explanation

### Approach: Sort + Fixed Anchor with Duplicate-Skipping Two Pointers
Sort the array `a` in non-decreasing order so duplicates are adjacent and two pointers `d`/`e` can sweep the remaining suffix in linear time for each anchor `c`. Early-break once `a[c] > 0` because no three positive numbers can sum to zero, and skip identical anchors and inner pointer duplicates after recording a valid triplet.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`), sorted in place |
| `b` | Result list storing all unique zero-sum triplets |
| `c` | Fixed anchor index iterating `0` to `a.length - 3` |
| `d` | Left two-pointer starting at `c + 1` |
| `e` | Right two-pointer starting at `a.length - 1` |
| `f` | Current triplet sum `a[c] + a[d] + a[e]` |

### Step-by-Step Walkthrough
1. Sort `a` ascending via `Arrays.sort(a)` and initialize result list `b`.
2. For each anchor `c` from `0` to `a.length - 3`:
   - If `a[c] > 0`, `break` (all remaining elements are positive).
   - If `c > 0 && a[c] == a[c - 1]`, `continue` to avoid duplicate triplets.
   - Initialize `d = c + 1` and `e = a.length - 1`.
   - While `d < e`, compute `f = a[c] + a[d] + a[e]`:
     - If `f == 0`: add `[a[c], a[d], a[e]]` to `b`, skip adjacent duplicates on both `d` and `e`, then advance `d++` and `e--`.
     - If `f < 0`: increment `d++` to increase the sum.
     - Else (`f > 0`): decrement `e--` to decrease the sum.
3. Return `b`.

### Edge Cases
- **All zeros (e.g., `[0, 0, 0, 0]`):** emits `[0, 0, 0]` exactly once because both anchor and inner duplicate skips fire.
- **No solution:** returns an empty list.
- **All positive numbers:** `if (a[c] > 0) break` exits immediately on iteration `0`.

### Complexity Analysis
- **Time Complexity:** $O(n^2)$ — $O(n \log n)$ sort followed by linear two-pointer scan for each of up to $n$ anchors.
- **Space Complexity:** $O(1)$ auxiliary (ignoring sort recursion stack and output list `b`).
