# 72. Edit Distance

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Space-optimized 1D Levenshtein DP tracking the diagonal value in a rolling variable
- **Problem Link:** https://leetcode.com/problems/edit-distance/
- **Submission:** [#2229256648](https://leetcode.com/problems/edit-distance/submissions/2229256648/) — Accepted (`1149 / 1149 testcases passed`)
- **Solved At:** Jan 01, 2027 11:48
- **Runtime:** 5 ms (Beats 83.74%)
- **Memory:** 43.90 MB (Beats 97.16%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int minDistance(String a, String b) {
        int c = a.length();
        int d = b.length();
        int[] e = new int[d + 1];
        for (int f = 0; f <= d; f++) {
            e[f] = f;
        }
        for (int f = 1; f <= c; f++) {
            int g = e[0];
            e[0] = f;
            for (int h = 1; h <= d; h++) {
                int i = e[h];
                if (a.charAt(f - 1) == b.charAt(h - 1)) {
                    e[h] = g;
                } else {
                    e[h] = 1 + Math.min(g, Math.min(e[h], e[h - 1]));
                }
                g = i;
            }
        }
        return e[d];
    }
}
```

## Explanation

### Approach: Rolling-Row Levenshtein DP

Reduce the classic `(c + 1) × (d + 1)` edit distance table to a single 1D array `e` of length `d + 1`. Before updating cell `e[h]`, save its previous value (representing `dp[f - 1][h]`, delete) in `i`; `g` holds the diagonal `dp[f - 1][h - 1]` (replace/match); and `e[h - 1]` already holds `dp[f][h - 1]` (insert). After updating `e[h]`, assign `g = i` for the next column.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Source string (`word1`) |
| `b` | Target string (`word2`) |
| `c` | Length of `a` |
| `d` | Length of `b` |
| `e` | 1D DP row storing edit distances for prefixes of `b` |
| `f` | Row index / prefix length of `a` |
| `g` | Diagonal previous value `dp[f - 1][h - 1]` |
| `h` | Column index / prefix length of `b` |
| `i` | Temporary backup of `dp[f - 1][h]` before overwriting `e[h]` |

### Step-by-Step Walkthrough

For `a = "horse", b = "ros"`:

- Init (`f = 0`): `e = [0, 1, 2, 3]`.
- After `f = 1` (`'h'`): `e = [1, 1, 2, 3]`.
- After `f = 2` (`'o'`): `e = [2, 2, 1, 2]`.
- After `f = 3` (`'r'`): `e = [3, 2, 2, 2]`.
- After `f = 4` (`'s'`): `e = [4, 3, 3, 2]`.
- After `f = 5` (`'e'`): `e = [5, 4, 4, 3]`.
- Returns `3`.

### Edge Cases

- Either string empty: returns the length of the other string.
- Identical strings: diagonal values stay `0`, returning `0`.

### Complexity Analysis

- **Time Complexity:** $O(c \cdot d)$ — fills every `(f, h)` transition once.
- **Space Complexity:** $O(d)$ — single row array `e`.
