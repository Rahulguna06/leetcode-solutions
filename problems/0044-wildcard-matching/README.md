# 44. Wildcard Matching

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Greedy two-pointer matching with star backtracking index
- **Problem Link:** https://leetcode.com/problems/wildcard-matching/
- **Submission:** [#2223011660](https://leetcode.com/problems/wildcard-matching/submissions/2223011660/) — Accepted (`1812 / 1812 testcases passed`)
- **Solved At:** Dec 23, 2026 10:07 IST (`2026-12-23T04:37:28Z`)
- **Runtime:** 3 ms (Beats 99.89%)
- **Memory:** 44.56 MB (Beats 94.40%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean isMatch(String a, String b) {
        int c = 0;
        int d = 0;
        int e = -1;
        int f = 0;
        while (c < a.length()) {
            if (d < b.length() && (b.charAt(d) == '?' || b.charAt(d) == a.charAt(c))) {
                c++;
                d++;
            } else if (d < b.length() && b.charAt(d) == '*') {
                e = d;
                f = c;
                d++;
            } else if (e != -1) {
                d = e + 1;
                f++;
                c = f;
            } else {
                return false;
            }
        }
        while (d < b.length() && b.charAt(d) == '*') {
            d++;
        }
        return d == b.length();
    }
}
```

## Explanation

### Approach: Greedy Two-Pointer Matching with Star Backtracking Index
Walk string `a` with pointer `c` and pattern `b` with pointer `d`. Advance both on an exact character match or `'?'`. When encountering `'*'`, record its position `e = d` and the string position `f = c` while greedily letting `'*'` match zero characters (`d++`). On any mismatch, if a previous `'*'` exists (`e != -1`), backtrack only to the **most recent** `'*'` — extending its match by one character (`f++`, `c = f`) and restarting `d = e + 1`. After exhausting `a`, skip any trailing `'*'` in `b`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string to match (`s`) |
| `b` | Wildcard pattern string (`p`) with `'?'` and `'*'` |
| `c` | Current scan index in `a` |
| `d` | Current scan index in `b` |
| `e` | Index of the most recent `'*'` seen in `b` (`-1` if none) |
| `f` | End index in `a` currently consumed by the most recent `'*'` |

### Step-by-Step Walkthrough
1. Initialize `c = 0`, `d = 0`, `e = -1`, and `f = 0`.
2. While `c < a.length()`:
   - If `d < b.length()` and `b.charAt(d)` is `'?'` or matches `a.charAt(c)`, increment both `c` and `d`.
   - Else if `d < b.length()` and `b.charAt(d) == '*'`, bookmark `e = d`, `f = c`, and advance `d++`.
   - Else if `e != -1`, rewind `d = e + 1`, let the last `'*'` consume one more character via `f++`, and set `c = f`.
   - Else no match and no active `'*'`; return `false`.
3. Consume any trailing `'*'` characters remaining in `b`.
4. Return `d == b.length()`.

### Edge Cases
- **Empty string with `"***"`:** main loop skips; trailing-star loop advances `d` to `b.length()`, returning `true`.
- **Multiple consecutive `'*'`:** bookmarking only the latest `'*'` is provably sufficient because earlier stars need never expand once a later star exists.
- **Pattern shorter than string without `'*'`:** `e == -1` triggers returning `false`.

### Complexity Analysis
- **Time Complexity:** $O(n \cdot m)$ worst case (typical linear time) — where $n = |a|$ and $m = |b|$.
- **Space Complexity:** $O(1)$ — constant scalar pointers only, avoiding an $O(n \cdot m)$ DP table.
