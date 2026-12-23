# 4. Median of Two Sorted Arrays

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Binary search partition on the shorter sorted array
- **Problem Link:** https://leetcode.com/problems/median-of-two-sorted-arrays/
- **Submission:** [#2222994526](https://leetcode.com/submissions/detail/2222994526/) — Accepted (`2099 / 2099 testcases passed`)
- **Solved At:** Dec 23, 2026 09:38 IST (`2026-12-23T04:08:33Z`)
- **Runtime:** 3 ms (Beats 99.58%)
- **Memory:** 48.16 MB (Beats 82.54%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) {
            return findMedianSortedArrays(b, a);
        }
        int c = a.length;
        int d = b.length;
        int e = 0;
        int f = c;
        while (e <= f) {
            int g = (e + f) / 2;
            int h = (c + d + 1) / 2 - g;
            int i = (g == 0) ? Integer.MIN_VALUE : a[g - 1];
            int j = (g == c) ? Integer.MAX_VALUE : a[g];
            int k = (h == 0) ? Integer.MIN_VALUE : b[h - 1];
            int l = (h == d) ? Integer.MAX_VALUE : b[h];
            if (i <= l && k <= j) {
                if ((c + d) % 2 == 1) {
                    return Math.max(i, k);
                }
                return ((double) Math.max(i, k) + Math.min(j, l)) / 2.0;
            } else if (i > l) {
                f = g - 1;
            } else {
                e = g + 1;
            }
        }
        return 0.0;
    }
}
```

## Explanation

### Approach: Binary Search on the Partition Point
We want to split `a` and `b` into a combined left half and right half such that:
1. The left half has `⌈(m + n) / 2⌉` elements total.
2. Every element on the left is `<=` every element on the right (`leftA <= rightB` and `leftB <= rightA`).

Because both arrays are sorted, binary searching the cut position `g` on the **shorter** array automatically fixes the cut `h` on the longer array and achieves logarithmic time.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a`, `b` | Sorted input arrays (swapped so `a.length <= b.length`) |
| `c`, `d` | Lengths of `a` and `b` |
| `e`, `f` | Binary search bounds `[low, high]` for cut `g` in `a` |
| `g` | Partition index in `a` (elements `0..g-1` on left) |
| `h` | Partition index in `b` (`(c + d + 1) / 2 - g`) |
| `i` | `maxLeftA` (`-∞` sentinel if `g == 0`) |
| `j` | `minRightA` (`+∞` sentinel if `g == c`) |
| `k` | `maxLeftB` (`-∞` sentinel if `h == 0`) |
| `l` | `minRightB` (`+∞` sentinel if `h == d`) |

### Step-by-Step Walkthrough
1. Ensure `a` is the shorter array so `h` never goes out of bounds and binary search runs on `min(m, n)`.
2. Pick midpoint cut `g = (e + f) / 2` and complementary cut `h = (c + d + 1) / 2 - g`.
3. Read the 4 boundary elements `i, j, k, l` using `Integer.MIN_VALUE` / `Integer.MAX_VALUE` sentinels when a cut sits at an edge.
4. If `i <= l && k <= j`, the partition is valid:
   - Odd total length: return `Math.max(i, k)` (the extra element belongs to the left half).
   - Even total length: return `((double) Math.max(i, k) + Math.min(j, l)) / 2.0` (cast to `double` to prevent integer overflow/truncation).
5. If `i > l`, cut `g` is too far right → move `f = g - 1`.
6. Otherwise `k > j`, cut `g` is too far left → move `e = g + 1`.

### Edge Cases
- One empty array (`a = []`): `g = 0` immediately uses sentinels and extracts the median directly from `b`.
- Extreme values near `Integer.MAX_VALUE`: casting `Math.max(i, k)` to `double` before adding avoids 32-bit overflow.

### Complexity Analysis
- **Time Complexity:** $O(\log(\min(m, n)))$ — binary search only over the shorter array.
- **Space Complexity:** $O(1)$ — constant variables only.
