# 36. Valid Sudoku

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Single-pass row/column/box bitmasks
- **Problem Link:** https://leetcode.com/problems/valid-sudoku/
- **Submission:** [#2223008633](https://leetcode.com/problems/valid-sudoku/submissions/2223008633/) — Accepted (`507 / 507 testcases passed`)
- **Solved At:** Dec 23, 2026 10:02 IST (`2026-12-23T04:32:10Z`)
- **Runtime:** 1 ms (Beats 100.00%)
- **Memory:** 46.04 MB (Beats 39.24%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean isValidSudoku(char[][] a) {
        int[] b = new int[9];
        int[] c = new int[9];
        int[] d = new int[9];
        for (int e = 0; e < 9; e++) {
            for (int f = 0; f < 9; f++) {
                char g = a[e][f];
                if (g == '.') {
                    continue;
                }
                int h = 1 << (g - '1');
                int i = (e / 3) * 3 + (f / 3);
                if ((b[e] & h) != 0 || (c[f] & h) != 0 || (d[i] & h) != 0) {
                    return false;
                }
                b[e] |= h;
                c[f] |= h;
                d[i] |= h;
            }
        }
        return true;
    }
}
```

## Explanation

### Approach: Single-Pass Row/Column/Box Bitmasks
Maintain three 9-element integer arrays (`b` for rows, `c` for columns, `d` for 3×3 sub-boxes) where bit `k` marks whether digit `k + 1` has been seen. For each filled cell `(e, f)`, compute its digit bit `h` and box index `i`, check for collisions with bitwise AND (`&`), and record the digit with bitwise OR (`|=`).

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input 9×9 Sudoku board (`board`) |
| `b` | 9-element bitmask array for rows |
| `c` | 9-element bitmask array for columns |
| `d` | 9-element bitmask array for 3×3 sub-boxes |
| `e` | Row index (`0` to `8`) |
| `f` | Column index (`0` to `8`) |
| `g` | Current cell character `a[e][f]` |
| `h` | Single-bit mask `1 << (g - '1')` for digit `'1'`–`'9'` |
| `i` | 3×3 sub-box index `(e / 3) * 3 + (f / 3)` (`0` to `8`) |

### Step-by-Step Walkthrough
1. Allocate three 9-element bitmask arrays `b`, `c`, and `d` initialized to `0`.
2. Iterate `e` from `0` to `8` and `f` from `0` to `8`:
   - Read `g = a[e][f]`; if `g == '.'`, skip the empty cell.
   - Compute digit bit `h = 1 << (g - '1')` and sub-box index `i = (e / 3) * 3 + (f / 3)`.
   - If `(b[e] & h) != 0 || (c[f] & h) != 0 || (d[i] & h) != 0`, a duplicate exists — return `false`.
   - Set bit `h` in `b[e]`, `c[f]`, and `d[i]` using `|=`.
3. Return `true` if no conflicts were found across all 81 cells.

### Edge Cases
- **Completely empty board (all `'.'`):** skips every cell and returns `true`.
- **Duplicate only within a 3×3 box (different row and column):** caught by `(d[i] & h) != 0`.
- **Valid partial board with no solution:** accepted as valid because the problem checks only current-state constraints.

### Complexity Analysis
- **Time Complexity:** $O(1)$ — fixed 9×9 board (81 cells inspected once with constant-time bit operations).
- **Space Complexity:** $O(1)$ — three fixed-size integer arrays of length 9.
