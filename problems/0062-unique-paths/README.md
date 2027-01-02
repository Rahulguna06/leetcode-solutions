# 62. Unique Paths

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Space-optimized 1D dynamic programming accumulating paths from top and left cells
- **Problem Link:** https://leetcode.com/problems/unique-paths/
- **Submission:** [#2226688068](https://leetcode.com/problems/unique-paths/submissions/2226688068/) — Accepted (`70 / 70 testcases passed`)
- **Solved At:** Dec 28, 2026 19:36
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 41.48 MB (Beats 81.47%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int uniquePaths(int m, int n) {
        int[] d = new int[n];
        Arrays.fill(d, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                d[j] += d[j - 1];
            }
        }
        return d[n - 1];
    }
}
```

## Explanation

### Approach: 1D Dynamic Programming

Each cell `(i, j)` can only be reached from `(i - 1, j)` (above) or `(i, j - 1)` (left). Initializing a single row array `d` of length `n` to all `1`s represents the top row. For each subsequent row, iterating `j` left-to-right updates `d[j] += d[j - 1]`, where the previous `d[j]` is the value from above and `d[j - 1]` is the updated value from the left.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `m` | Number of rows in the grid |
| `n` | Number of columns in the grid |
| `d` | 1D DP array storing path counts for the current row |
| `i` | Row loop index (`1..m-1`) |
| `j` | Column loop index (`1..n-1`) |

### Step-by-Step Walkthrough

For `m = 3, n = 2`:

- Init: `d = [1, 1]` (row 0)
- `i = 1`: `d[1] += d[0]` -> `d = [1, 2]`
- `i = 2`: `d[1] += d[0]` -> `d = [1, 3]`
- Returns `3`.

### Edge Cases

- `m = 1` or `n = 1`: loops do not execute; returns `d[n - 1] = 1`.

### Complexity Analysis

- **Time Complexity:** $O(m \cdot n)$ — updates each cell once.
- **Space Complexity:** $O(n)$ — stores only one row of DP values.
