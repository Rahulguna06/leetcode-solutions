# 74. Search a 2D Matrix

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Binary search over the sorted matrix treated as a virtual flattened 1D array
- **Problem Link:** https://leetcode.com/problems/search-a-2d-matrix/
- **Submission:** [#2229257741](https://leetcode.com/problems/search-a-2d-matrix/submissions/2229257741/) — Accepted (`133 / 133 testcases passed`)
- **Solved At:** Jan 01, 2027 11:50
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.74 MB (Beats 9.83%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean searchMatrix(int[][] a, int b) {
        int c = a.length;
        int d = a[0].length;
        int e = 0;
        int f = c * d - 1;
        while (e <= f) {
            int g = e + (f - e) / 2;
            int h = a[g / d][g % d];
            if (h == b) {
                return true;
            } else if (h < b) {
                e = g + 1;
            } else {
                f = g - 1;
            }
        }
        return false;
    }
}
```

## Explanation

### Approach: Single Flattened Binary Search

Because each row is sorted and strictly greater than the previous row's last element, the `c × d` matrix behaves as a single sorted array of length `c * d`. Map any virtual index `g` back to 2D coordinates `(g / d, g % d)` and run standard binary search between `0` and `c * d - 1`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input sorted `c × d` matrix |
| `b` | Target value |
| `c` | Number of rows |
| `d` | Number of columns |
| `e` | Lower bound of virtual 1D index |
| `f` | Upper bound of virtual 1D index |
| `g` | Midpoint virtual index |
| `h` | Matrix value at `a[g / d][g % d]` |

### Step-by-Step Walkthrough

For `a = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], b = 3`:

- `c = 3, d = 4`, search range `[0, 11]`.
- `g = 5` -> `a[1][1] = 11 > 3` -> `f = 4`.
- `g = 2` -> `a[0][2] = 5 > 3` -> `f = 1`.
- `g = 0` -> `a[0][0] = 1 < 3` -> `e = 1`.
- `g = 1` -> `a[0][1] = 3 == 3` -> returns `true`.

### Edge Cases

- `1 × 1` matrix: searches `[0, 0]` cleanly and compares `a[0][0]` with `b`.
- Target smaller than `a[0][0]` or larger than `a[c - 1][d - 1]`: loop exits with `e > f` and returns `false`.

### Complexity Analysis

- **Time Complexity:** $O(\log(c \cdot d))$ — halves the virtual search interval each iteration.
- **Space Complexity:** $O(1)$ — constant extra index variables.
