# 52. N-Queens II

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Row-by-row backtracking counting placements with column/diagonal boolean arrays
- **Problem Link:** https://leetcode.com/problems/n-queens-ii/
- **Submission:** [#2226682718](https://leetcode.com/problems/n-queens-ii/submissions/2226682718/) — Accepted (`9 / 9 testcases passed`)
- **Solved At:** Dec 28, 2026 19:28 IST (`2026-12-28T13:58:58Z`)
- **Runtime:** 1 ms (Beats 92.28%)
- **Memory:** 41.46 MB (Beats 72.15%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int totalNQueens(int n) {
        boolean[] c = new boolean[n];
        boolean[] d = new boolean[2 * n];
        boolean[] e = new boolean[2 * n];
        return dfs(0, n, c, d, e);
    }

    private int dfs(int i, int n, boolean[] c, boolean[] d, boolean[] e) {
        if (i == n) {
            return 1;
        }
        int s = 0;
        for (int j = 0; j < n; j++) {
            int p = i - j + n;
            int q = i + j;
            if (c[j] || d[p] || e[q]) {
                continue;
            }
            c[j] = d[p] = e[q] = true;
            s += dfs(i + 1, n, c, d, e);
            c[j] = d[p] = e[q] = false;
        }
        return s;
    }
}
```

## Explanation

### Approach: Row-by-Row Backtracking Counting Placements with Column/Diagonal Boolean Arrays
Reuse the same row-by-row N-Queens placement constraint checking as #51, but drop the 2D character board completely because only the count of distinct valid solutions is required. Accumulate valid completions directly in integer `s` while marking and unmarking column (`c`), main-diagonal (`d`), and anti-diagonal (`e`) boolean arrays in $O(1)$.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `n` | Board dimension and number of queens to place |
| `c` | Boolean array marking occupied columns (`j`) |
| `d` | Boolean array marking occupied main diagonals (`i - j + n`) |
| `e` | Boolean array marking occupied anti-diagonals (`i + j`) |
| `i` | Current row being assigned a queen in `dfs` |
| `j` | Candidate column index (`0` to `n - 1`) |
| `s` | Count of valid completions discovered from row `i` onward |
| `p` | Offset main-diagonal index `i - j + n` |
| `q` | Anti-diagonal index `i + j` |

### Step-by-Step Walkthrough
1. Allocate boolean arrays `c[n]`, `d[2 * n]`, and `e[2 * n]`.
2. Call `dfs(0, n, c, d, e)`:
   - Base case: when `i == n`, all queens are placed safely; return `1`.
   - Initialize `s = 0` and try each column `j` from `0` to `n - 1`:
     - Compute `p = i - j + n` and `q = i + j`; skip if `c[j] || d[p] || e[q]`.
     - Mark all three `true`, add `dfs(i + 1, n, c, d, e)` to `s`, then reset all three `false`.
   - Return `s`.

### Edge Cases
- **`n = 1`:** returns `1`.
- **`n = 2` or `n = 3`:** returns `0`.
- **Memory efficiency vs. #51:** omits board allocation and string serialization, keeping space strictly $O(n)$.

### Complexity Analysis
- **Time Complexity:** $O(n!)$ — explores valid partial placements with column and diagonal pruning.
- **Space Complexity:** $O(n)$ — three 1D boolean arrays (`c`, `d`, `e`) plus recursion depth `n`.
