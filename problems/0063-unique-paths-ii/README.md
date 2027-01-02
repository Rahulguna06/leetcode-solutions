# 63. Unique Paths II

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Space-optimized 1D dynamic programming resetting counts to `0` at obstacle cells
- **Problem Link:** https://leetcode.com/problems/unique-paths-ii/
- **Submission:** [#2226688426](https://leetcode.com/problems/unique-paths-ii/submissions/2226688426/) — Accepted (`43 / 43 testcases passed`)
- **Solved At:** Dec 28, 2026 19:36
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.98 MB (Beats 62.10%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int uniquePathsWithObstacles(int[][] a) {
        int m = a.length;
        int n = a[0].length;
        if (a[0][0] == 1) {
            return 0;
        }
        int[] d = new int[n];
        d[0] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] == 1) {
                    d[j] = 0;
                } else if (j > 0) {
                    d[j] += d[j - 1];
                }
            }
        }
        return d[n - 1];
    }
}
```

## Explanation

### Approach: 1D Dynamic Programming with Obstacles

If the starting cell `a[0][0]` is blocked, immediately return `0`. Otherwise seed `d[0] = 1` and scan row by row. At each cell `(i, j)`, if `a[i][j] == 1` set `d[j] = 0` so no paths pass through it; otherwise for `j > 0`, add `d[j - 1]` (ways from the left) into `d[j]` (ways from above).

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input `m × n` obstacle grid (`1` = obstacle, `0` = open) |
| `m` | Number of rows |
| `n` | Number of columns |
| `d` | 1D DP array tracking path counts for the current row |
| `i` | Row loop index |
| `j` | Column loop index |

### Step-by-Step Walkthrough

For `a = [[0,0,0],[0,1,0],[0,0,0]]`:

- Row 0: `d = [1, 1, 1]`
- Row 1: `j=0 -> 1`, `j=1 -> 0` (obstacle), `j=2 -> 1 + 0 = 1` -> `d = [1, 0, 1]`
- Row 2: `j=0 -> 1`, `j=1 -> 0 + 1 = 1`, `j=2 -> 1 + 1 = 2` -> `d = [1, 1, 2]`
- Returns `2`.

### Edge Cases

- Obstacle at start `a[0][0] == 1`: returns `0` immediately.
- Obstacle at destination `a[m-1][n-1] == 1`: sets `d[n - 1] = 0` on the final cell.

### Complexity Analysis

- **Time Complexity:** $O(m \cdot n)$ — visits each cell once.
- **Space Complexity:** $O(n)$ — single rolling row array `d`.
