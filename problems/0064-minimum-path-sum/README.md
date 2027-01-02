# 64. Minimum Path Sum

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Space-optimized 1D dynamic programming taking the minimum of top and left path sums
- **Problem Link:** https://leetcode.com/problems/minimum-path-sum/
- **Submission:** [#2226688752](https://leetcode.com/problems/minimum-path-sum/submissions/2226688752/) — Accepted (`66 / 66 testcases passed`)
- **Solved At:** Dec 28, 2026 19:36
- **Runtime:** 3 ms (Beats 78.80%)
- **Memory:** 49.75 MB (Beats 56.86%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int minPathSum(int[][] a) {
        int m = a.length;
        int n = a[0].length;
        int[] d = new int[n];
        d[0] = a[0][0];
        for (int j = 1; j < n; j++) {
            d[j] = d[j - 1] + a[0][j];
        }
        for (int i = 1; i < m; i++) {
            d[0] += a[i][0];
            for (int j = 1; j < n; j++) {
                d[j] = Math.min(d[j], d[j - 1]) + a[i][j];
            }
        }
        return d[n - 1];
    }
}
```

## Explanation

### Approach: 1D Dynamic Programming

Initialize `d` with prefix sums along the first row. For each subsequent row `i`, update `d[0] += a[i][0]` (only reachable from above), then for each column `j >= 1`, set `d[j] = Math.min(d[j], d[j - 1]) + a[i][j]`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input `m × n` cost grid |
| `m` | Number of rows |
| `n` | Number of columns |
| `d` | 1D DP array storing minimum path sums for the current row |
| `j` | Column loop index |
| `i` | Row loop index |

### Step-by-Step Walkthrough

For `a = [[1,3,1],[1,5,1],[4,2,1]]`:

- Row 0: `d = [1, 4, 5]`
- Row 1: `d[0]=2`, `d[1]=min(4,2)+5=7`, `d[2]=min(5,7)+1=6` -> `[2, 7, 6]`
- Row 2: `d[0]=6`, `d[1]=min(7,6)+2=8`, `d[2]=min(6,8)+1=7` -> `[6, 8, 7]`
- Returns `7`.

### Edge Cases

- `1 × 1` grid: neither loop runs; returns `a[0][0]`.
- Single row or single column: accumulates sums along the single available axis.

### Complexity Analysis

- **Time Complexity:** $O(m \cdot n)$ — visits each cell once.
- **Space Complexity:** $O(n)$ — stores one rolling row array `d`.
