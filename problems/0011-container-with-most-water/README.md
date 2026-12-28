# 11. Container With Most Water

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Two-pointer greedy shrinking from widest window
- **Problem Link:** https://leetcode.com/problems/container-with-most-water/
- **Submission:** [#2222997814](https://leetcode.com/problems/container-with-most-water/submissions/2222997814/) — Accepted (`65 / 65 testcases passed`)
- **Solved At:** Dec 23, 2026 09:44 IST (`2026-12-23T04:14:26Z`)
- **Runtime:** 5 ms (Beats 84.97%)
- **Memory:** 76.71 MB (Beats 63.50%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int maxArea(int[] a) {
        int b = 0;
        int c = a.length - 1;
        int d = 0;
        while (b < c) {
            int e = Math.min(a[b], a[c]);
            d = Math.max(d, e * (c - b));
            if (a[b] < a[c]) {
                b++;
            } else {
                c--;
            }
        }
        return d;
    }
}
```

## Explanation

### Approach: Two-Pointer Greedy Shrinking from Widest Window
Start pointers `b` and `c` at opposite ends of array `a` to maximize initial width `c - b`. At each step, compute the trapped area bounded by the shorter wall `e = Math.min(a[b], a[c])`. Moving the taller wall inward can only shrink the width without raising the height limit, so always advance the shorter side inward to look for a taller bounding line.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array of vertical line heights (`height`) |
| `b` | Left pointer starting at index `0` |
| `c` | Right pointer starting at index `a.length - 1` |
| `d` | Best (maximum) container area found so far |
| `e` | Limiting wall height `Math.min(a[b], a[c])` for current pair |

### Step-by-Step Walkthrough
1. Initialize `b = 0`, `c = a.length - 1`, and `d = 0`.
2. While `b < c`:
   - Compute limiting height `e = Math.min(a[b], a[c])`.
   - Update `d = Math.max(d, e * (c - b))`.
   - If `a[b] < a[c]`, increment `b++`; otherwise decrement `c--`.
3. Return `d`.

### Edge Cases
- **Minimum length (2 lines):** evaluates the single pair `(0, 1)` and exits.
- **Equal heights (`a[b] == a[c]`):** advancing either side (`c--`) is optimal because any strictly narrower container reusing either wall cannot exceed the current height.
- **Zero-height walls:** produces area `0` and naturally skips past zeros.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — each iteration moves either `b` right or `c` left, visiting at most `n - 1` pairs.
- **Space Complexity:** $O(1)$ — uses only scalar integer variables.
