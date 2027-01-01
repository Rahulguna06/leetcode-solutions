# 32. Longest Valid Parentheses

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Two-pass left/right parentheses counter scan
- **Problem Link:** https://leetcode.com/problems/longest-valid-parentheses/
- **Submission:** [#2223006826](https://leetcode.com/problems/longest-valid-parentheses/submissions/2223006826/) — Accepted (`237 / 237 testcases passed`)
- **Solved At:** Dec 23, 2026 09:59 IST (`2026-12-23T04:29:16Z`)
- **Runtime:** 2 ms (Beats 99.97%)
- **Memory:** 44.48 MB (Beats 88.20%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int longestValidParentheses(String a) {
        int b = 0;
        int c = 0;
        int d = 0;
        for (int e = 0; e < a.length(); e++) {
            if (a.charAt(e) == '(') {
                b++;
            } else {
                c++;
            }
            if (b == c) {
                d = Math.max(d, 2 * c);
            } else if (c > b) {
                b = 0;
                c = 0;
            }
        }
        b = 0;
        c = 0;
        for (int f = a.length() - 1; f >= 0; f--) {
            if (a.charAt(f) == '(') {
                b++;
            } else {
                c++;
            }
            if (b == c) {
                d = Math.max(d, 2 * b);
            } else if (b > c) {
                b = 0;
                c = 0;
            }
        }
        return d;
    }
}
```

## Explanation

### Approach: Two-Pass Left/Right Parentheses Counter Scan
Track counts of `'('` (`b`) and `')'` (`c`) without a stack. On the left-to-right pass, whenever `b == c`, update the best length `d` to `2 * c`; whenever `c > b`, the current prefix has an unmatched `')'` so reset both counters to `0`. A symmetric right-to-left pass catches valid substrings preceded by unmatched `'('` (such as `"(()"`), resetting whenever `b > c`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input parentheses string (`s`) |
| `b` | Running count of `'('` characters in the current scan segment |
| `c` | Running count of `')'` characters in the current scan segment |
| `d` | Maximum valid parentheses substring length found so far |
| `e` | Left-to-right loop index (`0` to `a.length() - 1`) |
| `f` | Right-to-left loop index (`a.length() - 1` down to `0`) |

### Step-by-Step Walkthrough
1. Initialize `b = 0`, `c = 0`, and `d = 0`.
2. Left-to-right pass with index `e`:
   - Increment `b` on `'('`, else increment `c`.
   - If `b == c`, set `d = Math.max(d, 2 * c)`.
   - Else if `c > b`, reset `b = 0` and `c = 0`.
3. Reset `b = 0` and `c = 0`.
4. Right-to-left pass with index `f`:
   - Increment `b` on `'('`, else increment `c`.
   - If `b == c`, set `d = Math.max(d, 2 * b)`.
   - Else if `b > c`, reset `b = 0` and `c = 0`.
5. Return `d`.

### Edge Cases
- **Empty string (`""`):** neither loop runs, returning `0`.
- **Excess opening parentheses (e.g., `"(()"`):** missed by the left-to-right pass since `b` stays greater than `c`, but caught cleanly on the right-to-left pass (`d = 2`).
- **Excess closing parentheses (e.g., `")()())"`):** unmatched `')'` resets both counters on the left-to-right pass so valid segments are measured independently (`d = 4`).

### Complexity Analysis
- **Time Complexity:** $O(n)$ — two linear passes over string `a` of length $n$.
- **Space Complexity:** $O(1)$ — uses only integer counters, avoiding stack or DP array storage.
