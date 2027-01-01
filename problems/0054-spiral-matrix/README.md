# 54. Spiral Matrix

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Layer-by-layer shrinking four-boundary traversal
- **Problem Link:** https://leetcode.com/problems/spiral-matrix/
- **Submission:** [#2226683454](https://leetcode.com/problems/spiral-matrix/submissions/2226683454/) — Accepted (`27 / 27 testcases passed`)
- **Solved At:** Dec 28, 2026 19:29 IST (`2026-12-28T13:59:56Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.71 MB (Beats 10.16%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<Integer> spiralOrder(int[][] a) {
        List<Integer> r = new ArrayList<>();
        int t = 0;
        int b = a.length - 1;
        int l = 0;
        int p = a[0].length - 1;
        while (t <= b && l <= p) {
            for (int j = l; j <= p; j++) {
                r.add(a[t][j]);
            }
            t++;
            for (int i = t; i <= b; i++) {
                r.add(a[i][p]);
            }
            p--;
            if (t <= b) {
                for (int j = p; j >= l; j--) {
                    r.add(a[b][j]);
                }
                b--;
            }
            if (l <= p) {
                for (int i = b; i >= t; i--) {
                    r.add(a[i][l]);
                }
                l++;
            }
        }
        return r;
    }
}
```

## Explanation

### Approach: Layer-by-Layer Shrinking Boundaries

Four boundary indices (`t`, `b`, `l`, `p`) delimit the unvisited submatrix. Each iteration traverses the top row left-to-right, the right column top-to-bottom, and (if rows/columns remain unvisited) the bottom row right-to-left and the left column bottom-to-top, shrinking the corresponding boundary inward after each edge.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input `m x n` matrix |
| `r` | Output list storing elements in spiral order |
| `t` | Current top row boundary |
| `b` | Current bottom row boundary |
| `l` | Current left column boundary |
| `p` | Current right column boundary |
| `j` | Column loop index for top and bottom row passes |
| `i` | Row loop index for right and left column passes |

### Step-by-Step Walkthrough

For `a = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]`:

- Init: `t = 0`, `b = 2`, `l = 0`, `p = 2`
- Layer 1:
  - Top row (`t = 0`, `j = 0..2`): add `1, 2, 3`; `t -> 1`
  - Right col (`p = 2`, `i = 1..2`): add `6, 9`; `p -> 1`
  - Bottom row (`t <= b`, `b = 2`, `j = 1..0`): add `8, 7`; `b -> 1`
  - Left col (`l <= p`, `l = 0`, `i = 1..1`): add `4`; `l -> 1`
- Layer 2 (`t = 1, b = 1, l = 1, p = 1`):
  - Top row: add `5`; `t -> 2`
  - Remaining loops skipped (`t > b`)
- Returns `[1, 2, 3, 6, 9, 8, 7, 4, 5]`.

### Edge Cases

- Single row (`1 x n`): top pass visits all elements; `t++` makes `t > b`, preventing duplicate reverse traversal.
- Single column (`m x 1`): top and right passes visit all elements; `p--` makes `l > p`, preventing duplicate upward traversal.
- `1 x 1` matrix: adds `a[0][0]` once and exits cleanly.
- Rectangular matrices (more rows than columns or vice versa): the `if (t <= b)` and `if (l <= p)` guards prevent double-counting the inner strip.

### Complexity Analysis

- **Time Complexity:** $O(m \cdot n)$ — each cell of the $m \times n$ matrix is visited and appended once.
- **Space Complexity:** $O(1)$ auxiliary — only boundary and loop variables are used (excluding the $O(m \cdot n)$ output list).
