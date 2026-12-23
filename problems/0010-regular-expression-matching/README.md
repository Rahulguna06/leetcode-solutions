# 10. Regular Expression Matching

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Bottom-up 2D dynamic programming
- **Problem Link:** https://leetcode.com/problems/regular-expression-matching/
- **Submission:** [#2222997065](https://leetcode.com/submissions/detail/2222997065/) — Accepted (`354 / 354 testcases passed`)
- **Solved At:** Dec 23, 2026 09:43 IST (`2026-12-23T04:13:07Z`)
- **Runtime:** 2 ms (Beats 83.30%)
- **Memory:** 42.98 MB (Beats 51.48%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean isMatch(String a, String b) {
        int c = a.length();
        int d = b.length();
        boolean[][] e = new boolean[c + 1][d + 1];
        e[0][0] = true;
        for (int f = 2; f <= d; f++) {
            if (b.charAt(f - 1) == '*') {
                e[0][f] = e[0][f - 2];
            }
        }
        for (int g = 1; g <= c; g++) {
            for (int h = 1; h <= d; h++) {
                char i = b.charAt(h - 1);
                if (i == '*') {
                    e[g][h] = e[g][h - 2];
                    char j = b.charAt(h - 2);
                    if (j == '.' || j == a.charAt(g - 1)) {
                        e[g][h] = e[g][h] || e[g - 1][h];
                    }
                } else if (i == '.' || i == a.charAt(g - 1)) {
                    e[g][h] = e[g - 1][h - 1];
                }
            }
        }
        return e[c][d];
    }
}
```

## Explanation

### Approach: Bottom-Up 2D Dynamic Programming
Define `e[g][h]` to be `true` iff the first `g` characters of text `a` match the first `h` characters of pattern `b`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string `s` |
| `b` | Pattern string `p` (supports `.` and `*`) |
| `c`, `d` | Lengths of `a` and `b` |
| `e` | DP table `boolean[c + 1][d + 1]` |
| `f` | Pattern prefix length while initializing empty-string matches |
| `g`, `h` | Current prefix lengths of `a` and `b` |
| `i` | Current pattern character `b.charAt(h - 1)` |
| `j` | Preceding pattern character `b.charAt(h - 2)` when `i == '*'` |

### Step-by-Step Walkthrough
1. **Base case:** `e[0][0] = true` (empty string matches empty pattern).
2. **Empty string vs pattern:** patterns like `"a*"` or `"a*b*"` can match `""` by treating each `x*` pair as zero occurrences (`e[0][f] = e[0][f - 2]`).
3. **Transitions for `g = 1..c`, `h = 1..d`:**
   - **Case `i == '*'`:**
     - Zero occurrences of `j*`: inherit `e[g][h - 2]`.
     - One or more occurrences: if `j == '.'` or `j == a.charAt(g - 1)`, we can consume one character of `a` while keeping `j*` active (`e[g - 1][h]`).
   - **Case literal or `'.'`:**
     - Matches iff `i == '.' || i == a.charAt(g - 1)`, inheriting diagonal `e[g - 1][h - 1]`.
4. Return `e[c][d]`.

### Edge Cases
- **`"ab"` vs `".*"`**: `'.'` repeats to match any sequence → `true`.
- **`"aab"` vs `"c*a*b"`**: `c*` matches 0 times, `a*` matches 2 times, `b` matches `b` → `true`.
- **`""` vs `"a*b*c*"`**: handled by the row-0 initialization loop → `true`.

### Complexity Analysis
- **Time Complexity:** $O(m \cdot n)$ — fills a `(m + 1) × (n + 1)` table once.
- **Space Complexity:** $O(m \cdot n)$ — for the DP table `e`.
