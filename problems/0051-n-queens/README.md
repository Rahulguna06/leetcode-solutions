# 51. N-Queens

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Row-by-row backtracking with column/diagonal boolean arrays
- **Problem Link:** https://leetcode.com/problems/n-queens/
- **Submission:** [#2226682331](https://leetcode.com/problems/n-queens/submissions/2226682331/) — Accepted (`9 / 9 testcases passed`)
- **Solved At:** Dec 28, 2026 19:28 IST (`2026-12-28T13:58:25Z`)
- **Runtime:** 1 ms (Beats 99.86%)
- **Memory:** 45.98 MB (Beats 77.95%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> r = new ArrayList<>();
        char[][] b = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(b[i], '.');
        }
        boolean[] c = new boolean[n];
        boolean[] d = new boolean[2 * n];
        boolean[] e = new boolean[2 * n];
        dfs(0, n, b, c, d, e, r);
        return r;
    }

    private void dfs(int i, int n, char[][] b, boolean[] c, boolean[] d, boolean[] e, List<List<String>> r) {
        if (i == n) {
            List<String> l = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                l.add(new String(b[j]));
            }
            r.add(l);
            return;
        }
        for (int j = 0; j < n; j++) {
            int p = i - j + n;
            int q = i + j;
            if (c[j] || d[p] || e[q]) {
                continue;
            }
            c[j] = d[p] = e[q] = true;
            b[i][j] = 'Q';
            dfs(i + 1, n, b, c, d, e, r);
            b[i][j] = '.';
            c[j] = d[p] = e[q] = false;
        }
    }
}
```

## Explanation

### Approach: Row-by-Row Backtracking with Column/Diagonal Boolean Arrays
Place exactly one queen per row `i` from `0` to `n - 1`, which guarantees no two queens share a row. Check column, main-diagonal (`i - j + n`), and anti-diagonal (`i + j`) conflicts in $O(1)$ using three boolean arrays (`c`, `d`, `e`). When `i == n`, serialize board `b` row by row into `r`, and on unwind restore both the cell and the three attack flags.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `n` | Board dimension and number of queens to place |
| `r` | Output `List<List<String>>` collecting valid board layouts |
| `b` | `n × n` character chessboard initialized with `'.'` |
| `c` | Boolean array marking occupied columns (`j`) |
| `d` | Boolean array marking occupied main diagonals (`i - j + n`) |
| `e` | Boolean array marking occupied anti-diagonals (`i + j`) |
| `i` | Initialization row index in `solveNQueens`; current queen row in `dfs` |
| `j` | Row-copy index at base case (`i == n`); candidate column index in `dfs` |
| `l` | Snapshot `List<String>` converting board `b` into strings |
| `p` | Offset main-diagonal index `i - j + n` |
| `q` | Anti-diagonal index `i + j` |

### Step-by-Step Walkthrough
1. Allocate result list `r`, fill `n × n` board `b` with `'.'`, and create boolean arrays `c[n]`, `d[2 * n]`, `e[2 * n]`.
2. Call `dfs(0, n, b, c, d, e, r)`:
   - Base case: when `i == n`, convert each row `b[j]` to a `String`, add list `l` to `r`, and return.
   - For each column `j` from `0` to `n - 1`:
     - Compute diagonal indices `p = i - j + n` and `q = i + j`.
     - Skip if `c[j] || d[p] || e[q]` is `true`.
     - Mark `c[j] = d[p] = e[q] = true`, place `'Q'` at `b[i][j]`, and recurse on row `i + 1`.
     - Restore `b[i][j] = '.'` and clear `c[j] = d[p] = e[q] = false`.
3. Return `r`.

### Edge Cases
- **`n = 1`:** places `'Q'` at `(0, 0)` and returns `[["Q"]]`.
- **`n = 2` or `n = 3`:** no valid arrangement exists; returns `[]`.
- **Negative main-diagonal difference (`i - j`):** offset by `+ n` keeps `p` strictly within `[1, 2n - 1]`.

### Complexity Analysis
- **Time Complexity:** $O(n!)$ — placing one queen per row with column and diagonal pruning shrinks branching from $n$ down to at most $1$.
- **Space Complexity:** $O(n^2)$ for board `b` + $O(n)$ for tracking arrays `c`, `d`, `e` and recursion stack (excluding output list `r`).
