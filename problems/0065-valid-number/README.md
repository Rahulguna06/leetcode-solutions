# 65. Valid Number

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Single-pass finite-state validation tracking seen digit, decimal point, and exponent flags
- **Problem Link:** https://leetcode.com/problems/valid-number/
- **Submission:** [#2226689090](https://leetcode.com/problems/valid-number/submissions/2226689090/) — Accepted (`1501 / 1501 testcases passed`)
- **Solved At:** Dec 28, 2026 19:37
- **Runtime:** 2 ms (Beats 99.54%)
- **Memory:** 43.42 MB (Beats 54.78%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public boolean isNumber(String s) {
        boolean d = false;
        boolean p = false;
        boolean e = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                d = true;
            } else if (c == '.') {
                if (p || e) {
                    return false;
                }
                p = true;
            } else if (c == 'e' || c == 'E') {
                if (e || !d) {
                    return false;
                }
                e = true;
                d = false;
            } else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else {
                return false;
            }
        }
        return d;
    }
}
```

## Explanation

### Approach: Single-Pass State Flags

Scan the string left-to-right while maintaining three booleans: `d` (seen a digit in the current part — mantissa or exponent), `p` (seen a dot `.`), and `e` (seen `e`/`E`). Reject duplicate dots or dots after an exponent, reject exponents with no prior digits or duplicate exponents (resetting `d = false` so the exponent requires its own digit), allow `+`/`-` only at index `0` or immediately after `e`/`E`, and reject all other characters.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `s` | Input candidate number string |
| `d` | True if at least one digit has been seen since start (or since `e`/`E`) |
| `p` | True if a decimal point `.` has been seen |
| `e` | True if an exponent marker `e`/`E` has been seen |
| `i` | Character index |
| `c` | Current character `s.charAt(i)` |

### Step-by-Step Walkthrough

For `s = "0"`:

- `i = 0`, `c = '0'`: sets `d = true`.
- Returns `true`.

For `s = "e"`:

- `i = 0`, `c = 'e'`: `d` is `false`, returns `false`.

### Edge Cases

- Lone dot `"."` or sign `"+"`: returns `false` because `d` stays `false`.
- Trailing exponent `"1e"` or `"1e+"`: returns `false` because `d` was reset to `false` on `'e'`.
- Valid leading/trailing dot `".5"`, `"5."`: accepted because `d` becomes `true` with `p = true`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — single linear scan.
- **Space Complexity:** $O(1)$ — three boolean flags.
