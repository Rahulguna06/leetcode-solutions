# 73. Set Matrix Zeroes

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** In-place marking using the first row and first column as zero flags
- **Problem Link:** https://leetcode.com/problems/set-matrix-zeroes/
- **Submission:** [#2229256971](https://leetcode.com/problems/set-matrix-zeroes/submissions/2229256971/) — Accepted (`215 / 215 testcases passed`)
- **Solved At:** Jan 01, 2027 11:48
- **Runtime:** 1 ms (Beats 99.99%)
- **Memory:** 47.53 MB (Beats 6.36%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public void setZeroes(int[][] a) {
        int b = a.length;
        int c = a[0].length;
        boolean d = false;
        boolean e = false;
        for (int f = 0; f < b; f++) {
            if (a[f][0] == 0) {
                e = true;
                break;
            }
        }
        for (int g = 0; g < c; g++) {
            if (a[0][g] == 0) {
                d = true;
                break;
            }
        }
        for (int f = 1; f < b; f++) {
            for (int g = 1; g < c; g++) {
                if (a[f][g] == 0) {
                    a[f][0] = 0;
                    a[0][g] = 0;
                }
            }
        }
        for (int f = 1; f < b; f++) {
            for (int g = 1; g < c; g++) {
                if (a[f][0] == 0 || a[0][g] == 0) {
                    a[f][g] = 0;
                }
            }
        }
        if (e) {
            for (int f = 0; f < b; f++) {
                a[f][0] = 0;
            }
        }
        if (d) {
            for (int g = 0; g < c; g++) {
                a[0][g] = 0;
            }
        }
    }
}
```

## Explanation

### Approach: First Row & Column as In-Place Markers

First record whether column `0` (`e`) or row `0` (`d`) originally contains any zero. Then scan the submatrix `f >= 1, g >= 1` and whenever `a[f][g] == 0`, mark `a[f][0] = 0` and `a[0][g] = 0`. A second pass over the submatrix zeroes every cell whose row or column marker is `0`. Finally, zero column `0` if `e` is true and row `0` if `d` is true.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input `b × c` matrix modified in place |
| `b` | Number of rows |
| `c` | Number of columns |
| `d` | True if row `0` originally contains a zero |
| `e` | True if column `0` originally contains a zero |
| `f` | Row index |
| `g` | Column index |

### Step-by-Step Walkthrough

For `a = [[1,1,1],[1,0,1],[1,1,1]]`:

- First column and first row have no zeros: `e = false`, `d = false`.
- Marking pass sees `a[1][1] == 0`, sets `a[1][0] = 0` and `a[0][1] = 0`.
- Submatrix zeroing sets `a[1][2] = 0` and `a[2][1] = 0`.
- `e` and `d` are false, leaving the remaining border cells intact.
- Result: `[[1,0,1],[0,0,0],[1,0,1]]`.

### Edge Cases

- `1 × 1` matrix: inner loops do not execute; `e` and `d` safely handle `[0]` and `[1]`.
- Zero located at `a[0][0]`: sets both `e = true` and `d = true`, so both border row and column are zeroed at the end.

### Complexity Analysis

- **Time Complexity:** $O(b \cdot c)$ — constant number of passes over the matrix.
- **Space Complexity:** $O(1)$ — reuses the first row and column plus two booleans.
