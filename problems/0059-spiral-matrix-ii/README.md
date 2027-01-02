# 59. Spiral Matrix II

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Layer-by-layer boundary simulation filling values `1` through `n²` in spiral order
- **Problem Link:** https://leetcode.com/problems/spiral-matrix-ii/
- **Submission:** [#2226686507](https://leetcode.com/problems/spiral-matrix-ii/submissions/2226686507/) — Accepted (`20 / 20 testcases passed`)
- **Solved At:** Dec 28, 2026 19:34
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.53 MB (Beats 23.75%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int[][] generateMatrix(int n) {
        int[][] a = new int[n][n];
        int t = 0;
        int b = n - 1;
        int l = 0;
        int r = n - 1;
        int v = 1;
        while (t <= b && l <= r) {
            for (int j = l; j <= r; j++) {
                a[t][j] = v++;
            }
            t++;
            for (int i = t; i <= b; i++) {
                a[i][r] = v++;
            }
            r--;
            if (t <= b) {
                for (int j = r; j >= l; j--) {
                    a[b][j] = v++;
                }
                b--;
            }
            if (l <= r) {
                for (int i = b; i >= t; i--) {
                    a[i][l] = v++;
                }
                l++;
            }
        }
        return a;
    }
}
```

## Explanation

### Approach: Layer-by-Layer Boundary Simulation

Maintain four shrinking boundaries — top (`t`), bottom (`b`), left (`l`), and right (`r`) — and a running value `v` starting at `1`. Each iteration fills the top row left-to-right, right column top-to-bottom, bottom row right-to-left (if rows remain), and left column bottom-to-top (if columns remain), tightening each boundary immediately after filling it.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `n` | Matrix dimension (`n × n`) |
| `a` | Output `n × n` matrix |
| `t` | Top unfilled row boundary |
| `b` | Bottom unfilled row boundary |
| `l` | Left unfilled column boundary |
| `r` | Right unfilled column boundary |
| `v` | Next integer value to write (`1` to `n²`) |
| `j` | Column loop index |
| `i` | Row loop index |

### Step-by-Step Walkthrough

For `n = 3`:

- Layer 1 (`t=0, b=2, l=0, r=2`): fills top `[1,2,3]`, right `[4,5]`, bottom `[6,7]`, left `[8]`; boundaries become `t=1, b=1, l=1, r=1`.
- Layer 2: fills center cell `a[1][1] = 9`; `t` becomes `2`, stopping the loop.
- Returns `[[1,2,3],[8,9,4],[7,6,5]]`.

### Edge Cases

- `n = 1`: fills `a[0][0] = 1`; the `if (t <= b)` and `if (l <= r)` guards prevent overwriting.
- Even `n` (e.g., `n = 2`): completes evenly in full rings with no center cell.

### Complexity Analysis

- **Time Complexity:** $O(n^2)$ — each cell in the `n × n` matrix is written exactly once.
- **Space Complexity:** $O(1)$ auxiliary space (excluding the required `n × n` output matrix `a`).
