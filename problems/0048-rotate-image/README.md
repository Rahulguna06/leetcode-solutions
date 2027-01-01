# 48. Rotate Image

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** In-place transpose followed by reversing each row
- **Problem Link:** https://leetcode.com/problems/rotate-image/
- **Submission:** [#2223013927](https://leetcode.com/problems/rotate-image/submissions/2223013927/) — Accepted (`21 / 21 testcases passed`)
- **Solved At:** Dec 23, 2026 10:11 IST (`2026-12-23T04:41:27Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.51 MB (Beats 6.11%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public void rotate(int[][] a) {
        int b = a.length;
        for (int c = 0; c < b; c++) {
            for (int d = c + 1; d < b; d++) {
                int e = a[c][d];
                a[c][d] = a[d][c];
                a[d][c] = e;
            }
        }
        for (int f = 0; f < b; f++) {
            int g = 0;
            int h = b - 1;
            while (g < h) {
                int i = a[f][g];
                a[f][g] = a[f][h];
                a[f][h] = i;
                g++;
                h--;
            }
        }
    }
}
```

## Explanation

### Approach: In-Place Transpose Followed by Reversing Each Row
A 90° clockwise rotation maps element `(row, col)` to `(col, n - 1 - row)`. Decompose that mapping into two simple in-place reflections: first transpose across the main diagonal `(row, col) -> (col, row)`, swapping only upper-triangle pairs (`d = c + 1 .. b - 1`), then reverse each row horizontally `(col, row) -> (col, n - 1 - row)` using converging pointers `g` and `h`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input $n \times n$ integer matrix (`matrix`), rotated in-place |
| `b` | Matrix dimension `a.length` ($n$) |
| `c` | Row index during transpose pass (`0` to `b - 1`) |
| `d` | Column index above the main diagonal during transpose (`c + 1` to `b - 1`) |
| `e` | Temporary integer holding `a[c][d]` during transpose swap |
| `f` | Row index during row-reversal pass (`0` to `b - 1`) |
| `g` | Left column pointer in row `f` (starts at `0`) |
| `h` | Right column pointer in row `f` (starts at `b - 1`) |
| `i` | Temporary integer holding `a[f][g]` during row-reversal swap |

### Step-by-Step Walkthrough
1. Store `b = a.length`.
2. Transpose in-place: for each `c` from `0` to `b - 1` and each `d` from `c + 1` to `b - 1`, swap `a[c][d]` and `a[d][c]` via temporary `e`.
3. Reverse each row in-place: for each row `f` from `0` to `b - 1`, initialize `g = 0` and `h = b - 1`; while `g < h`, swap `a[f][g]` and `a[f][h]` via temporary `i`, then do `g++` and `h--`.

### Edge Cases
- **1×1 matrix:** neither inner loop executes, leaving the single element unchanged.
- **2×2 matrix:** swaps `(0, 1) <-> (1, 0)` during transpose, then reverses both rows to finish the 90° clockwise turn.
- **Odd vs. even `n`:** diagonal elements stay fixed during transpose, and the center column stays fixed when `g == h`.

### Complexity Analysis
- **Time Complexity:** $O(n^2)$ — visits the upper triangle once for transpose and each row once for reversal.
- **Space Complexity:** $O(1)$ — all element swaps happen in-place.
