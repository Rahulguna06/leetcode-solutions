# 8. String to Integer (atoi)

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sequential state scan (whitespace → sign → digits → clamping)
- **Problem Link:** https://leetcode.com/problems/string-to-integer-atoi/
- **Submission:** [#2222996667](https://leetcode.com/submissions/detail/2222996667/) — Accepted (`1096 / 1096 testcases passed`)
- **Solved At:** Dec 23, 2026 09:42 IST (`2026-12-23T04:12:22Z`)
- **Runtime:** 2 ms (Beats 99.52%)
- **Memory:** 43.00 MB (Beats 92.24%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int myAtoi(String a) {
        int b = a.length();
        int c = 0;
        while (c < b && a.charAt(c) == ' ') {
            c++;
        }
        if (c == b) {
            return 0;
        }
        int d = 1;
        if (a.charAt(c) == '+' || a.charAt(c) == '-') {
            d = (a.charAt(c) == '-') ? -1 : 1;
            c++;
        }
        int e = 0;
        int f = Integer.MAX_VALUE / 10;
        while (c < b) {
            char g = a.charAt(c);
            if (g < '0' || g > '9') {
                break;
            }
            int h = g - '0';
            if (e > f || (e == f && h > 7)) {
                return d == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            e = e * 10 + h;
            c++;
        }
        return d * e;
    }
}
```

## Explanation

### Approach: Four-Stage Linear Parser with Clamping
Scan the string once through exact specification stages: skip leading spaces, read an optional sign, accumulate consecutive ASCII digits while clamping before 32-bit overflow, and apply the sign.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string `s` |
| `b` | Length of `a` |
| `c` | Current scan index |
| `d` | Sign multiplier (`+1` or `-1`) |
| `e` | Unsigned magnitude accumulated so far |
| `f` | Precomputed `Integer.MAX_VALUE / 10` (`214748364`) |
| `g` | Current character `a.charAt(c)` |
| `h` | Numeric digit value (`g - '0'`) |

### Step-by-Step Walkthrough
1. Skip leading `' '` characters. If we reach the end (`c == b`), return `0`.
2. Check for an optional `'+'` or `'-'`, record sign in `d`, and advance `c`.
3. Loop through digits `'0'..'9'`, stopping immediately at the first non-digit character.
4. Before updating `e = e * 10 + h`, check `e > f || (e == f && h > 7)`.
   - Notice why `h > 7` also works for `-2147483648` (`d = -1, h = 8`): it returns `Integer.MIN_VALUE` directly without overflowing `e`!
5. Return `d * e`.

### Edge Cases
- **Whitespace-only / empty string**: returns `0`.
- **Double sign `"+-12"`**: after consuming `'+'`, `'-'` is non-digit, breaks immediately and returns `0`.
- **Exact `-2147483648` and `<-2147483648`**: both trigger the clamp branch and return `Integer.MIN_VALUE`.
- **Trailing garbage `"4193 with words"`**: stops at `' '` and returns `4193`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single forward scan through the string.
- **Space Complexity:** $O(1)$ — no substring allocations or regexes.
