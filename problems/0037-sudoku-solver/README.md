# 37. Sudoku Solver

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Bitmask backtracking with MRV (minimum remaining values)
- **Problem Link:** https://leetcode.com/problems/sudoku-solver/
- **Submission:** [#2223008980](https://leetcode.com/problems/sudoku-solver/submissions/2223008980/) — Accepted (`10 / 10 testcases passed`)
- **Solved At:** Dec 23, 2026 10:02 IST (`2026-12-23T04:32:44Z`)
- **Runtime:** 3 ms (Beats 99.85%)
- **Memory:** 42.36 MB (Beats 55.43%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public void solveSudoku(char[][] a) {
        int[] b = new int[9];
        int[] c = new int[9];
        int[] d = new int[9];
        int[] e = new int[81];
        int f = 0;
        for (int g = 0; g < 9; g++) {
            for (int h = 0; h < 9; h++) {
                if (a[g][h] == '.') {
                    e[f++] = g * 9 + h;
                } else {
                    int i = 1 << (a[g][h] - '1');
                    int j = (g / 3) * 3 + (h / 3);
                    b[g] |= i;
                    c[h] |= i;
                    d[j] |= i;
                }
            }
        }
        go(a, b, c, d, e, f, 0);
    }

    private boolean go(char[][] a, int[] b, int[] c, int[] d, int[] e, int f, int g) {
        if (g == f) {
            return true;
        }
        int h = g;
        int i = 10;
        int j = 0;
        for (int k = g; k < f; k++) {
            int l = e[k];
            int m = l / 9;
            int n = l % 9;
            int o = (m / 3) * 3 + (n / 3);
            int p = ~(b[m] | c[n] | d[o]) & 511;
            int q = Integer.bitCount(p);
            if (q < i) {
                i = q;
                h = k;
                j = p;
                if (q == 1) {
                    break;
                }
            }
        }
        if (i == 0) {
            return false;
        }
        int r = e[h];
        e[h] = e[g];
        e[g] = r;
        int s = r / 9;
        int t = r % 9;
        int u = (s / 3) * 3 + (t / 3);
        while (j != 0) {
            int v = j & -j;
            j -= v;
            int w = Integer.numberOfTrailingZeros(v);
            a[s][t] = (char) ('1' + w);
            b[s] |= v;
            c[t] |= v;
            d[u] |= v;
            if (go(a, b, c, d, e, f, g + 1)) {
                return true;
            }
            b[s] ^= v;
            c[t] ^= v;
            d[u] ^= v;
            a[s][t] = '.';
        }
        int x = e[h];
        e[h] = e[g];
        e[g] = x;
        return false;
    }
}
```

## Explanation

### Approach: Bitmask Backtracking with MRV (Minimum Remaining Values)
Precompute 9-bit row (`b`), column (`c`), and 3×3 sub-box (`d`) masks and store every empty cell coordinate as `row * 9 + col` in `e`. At each recursive step `g`, apply the **Minimum Remaining Values (MRV)** heuristic: scan remaining empty cells `e[g .. f - 1]`, compute the valid candidate bitmask `~(b[m] | c[n] | d[o]) & 511`, and pick the cell with the fewest options (breaking immediately on a forced single candidate `q == 1`, or pruning immediately on a dead end `i == 0`). Swap the chosen cell into slot `g`, iterate candidate bits using `j & -j`, recurse, and restore masks via XOR (`^=`) plus the empty-cell swap on backtrack.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input 9×9 Sudoku board (`board`), solved in-place |
| `b` | 9-element row bitmask array |
| `c` | 9-element column bitmask array |
| `d` | 9-element 3×3 sub-box bitmask array |
| `e` | Empty-cell coordinate array (`row * 9 + col`, capacity 81) |
| `f` | Total number of empty cells stored in `e` |
| `g` | Row index (`0`–`8`) in `solveSudoku`; current recursion slot index in `go` |
| `h` | Column index (`0`–`8`) in `solveSudoku`; index of MRV-selected cell in `e` in `go` |
| `i` | Digit bit `1 << (a[g][h] - '1')` in `solveSudoku`; smallest candidate count (init `10`) in `go` |
| `j` | Box index `(g / 3) * 3 + (h / 3)` in `solveSudoku`; candidate bitmask of MRV cell in `go` |
| `k` | Loop index scanning remaining empty cells `g` to `f - 1` |
| `l` | Encoded cell coordinate `e[k]` |
| `m` | Row index `l / 9` of candidate cell |
| `n` | Column index `l % 9` of candidate cell |
| `o` | Sub-box index `(m / 3) * 3 + (n / 3)` of candidate cell |
| `p` | Valid digit bitmask `~(b[m] \| c[n] \| d[o]) & 511` |
| `q` | Count of valid candidates `Integer.bitCount(p)` |
| `r` | Selected MRV cell coordinate swapped into `e[g]` |
| `s` | Row index `r / 9` of selected cell |
| `t` | Column index `r % 9` of selected cell |
| `u` | Sub-box index `(s / 3) * 3 + (t / 3)` of selected cell |
| `v` | Lowest set candidate bit `j & -j` currently being tried |
| `w` | Zero-based digit offset `Integer.numberOfTrailingZeros(v)` (`'1' + w` gives the digit char) |
| `x` | Temporary variable restoring the swapped entries `e[h]` and `e[g]` on backtrack |

### Step-by-Step Walkthrough
1. Initialize bitmask arrays `b`, `c`, `d` and empty-cell list `e` with count `f = 0`.
2. Scan all 81 cells: record empty coordinates `g * 9 + h` in `e`; for preset digits, set bit `1 << (a[g][h] - '1')` in row `b[g]`, column `c[h]`, and box `d[j]`.
3. Call `go(a, b, c, d, e, f, 0)`:
   - Base case: if `g == f`, all empty cells are filled; return `true`.
   - Select MRV cell `h` with smallest candidate count `i` and candidate mask `j` across `k = g .. f - 1` (early break if `q == 1`).
   - If `i == 0`, dead end reached; return `false`.
   - Swap `e[h]` with `e[g]` and unpack `(s, t, u)`.
   - For each set bit `v = j & -j` in `j`: place `(char) ('1' + w)` on board, set bit `v` in `b[s]`, `c[t]`, `d[u]`, and recurse on `g + 1`. On failure, undo masks with `^= v` and reset `a[s][t] = '.'`.
   - Swap `e[h]` and `e[g]` back and return `false`.

### Edge Cases
- **Forced singles (`q == 1`):** MRV stops scanning immediately and places the sole valid digit without unnecessary branching.
- **Dead-end pruning (`i == 0`):** immediately backtracks without modifying the board or recursing further.
- **Unwinding empty-cell order:** swapping `e[h]` and `e[g]` back keeps the remaining-cells partition intact for sibling branches.

### Complexity Analysis
- **Time Complexity:** $O(9^k)$ worst case for $k$ empty cells — heavily pruned in practice by MRV ordering and constant-time bitmask filtering.
- **Space Complexity:** $O(k)$ — recursion stack depth is at most $k \le 81$, alongside fixed-size arrays (`b`, `c`, `d`, `e`).
