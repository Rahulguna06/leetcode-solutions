# 16. 3Sum Closest

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sort + fixed anchor with converging two pointers tracking closest sum
- **Problem Link:** https://leetcode.com/problems/3sum-closest/
- **Submission:** [#2222999710](https://leetcode.com/problems/3sum-closest/submissions/2222999710/) — Accepted (`110 / 110 testcases passed`)
- **Solved At:** Dec 23, 2026 09:47 IST (`2026-12-23T04:17:46Z`)
- **Runtime:** 17 ms (Beats 87.01%)
- **Memory:** 45.30 MB (Beats 14.21%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int threeSumClosest(int[] a, int b) {
        java.util.Arrays.sort(a);
        int c = a[0] + a[1] + a[2];
        for (int d = 0; d < a.length - 2; d++) {
            int e = d + 1;
            int f = a.length - 1;
            while (e < f) {
                int g = a[d] + a[e] + a[f];
                if (Math.abs(g - b) < Math.abs(c - b)) {
                    c = g;
                }
                if (g < b) {
                    e++;
                } else if (g > b) {
                    f--;
                } else {
                    return g;
                }
            }
        }
        return c;
    }
}
```

## Explanation

### Approach: Sort + Fixed Anchor with Converging Two Pointers Tracking Closest Sum
Sort the array `a` in ascending order and initialize the best sum `c` to the first three elements. For each fixed anchor index `d`, run two converging pointers `e` (left) and `f` (right) inward: update `c` whenever the current sum `g` is strictly closer to target `b`, advance `e` when `g < b`, decrement `f` when `g > b`, and return immediately on an exact match.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`), sorted in-place |
| `b` | Target sum (`target`) |
| `c` | Closest triplet sum seen so far (initialized to `a[0] + a[1] + a[2]`) |
| `d` | Outer loop index anchoring the first element of the triplet |
| `e` | Left pointer starting at `d + 1` |
| `f` | Right pointer starting at `a.length - 1` |
| `g` | Current triplet sum `a[d] + a[e] + a[f]` |

### Step-by-Step Walkthrough
1. Sort `a` ascending via `java.util.Arrays.sort(a)`.
2. Initialize `c = a[0] + a[1] + a[2]`.
3. For each anchor `d` from `0` to `a.length - 3`:
   - Set `e = d + 1` and `f = a.length - 1`.
   - While `e < f`:
     - Compute `g = a[d] + a[e] + a[f]`.
     - If `Math.abs(g - b) < Math.abs(c - b)`, update `c = g`.
     - If `g < b`, increment `e` to increase the sum; else if `g > b`, decrement `f` to decrease the sum; else return `g` immediately.
4. Return `c`.

### Edge Cases
- **Array length exactly 3:** returns `a[0] + a[1] + a[2]` after one iteration.
- **Exact match found:** returns `g` immediately without scanning remaining anchors.
- **Negative values and duplicates:** sorting plus `Math.abs` comparison handles negative targets and repeated values accurately.

### Complexity Analysis
- **Time Complexity:** $O(n^2)$ — sorting takes $O(n \log n)$, followed by an outer loop with a linear two-pointer scan.
- **Space Complexity:** $O(1)$ auxiliary (ignoring the sorting stack space).
