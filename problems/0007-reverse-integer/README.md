# 7. Reverse Integer

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Pop/push base-10 digits with pre-multiplication 32-bit overflow guards
- **Problem Link:** https://leetcode.com/problems/reverse-integer/
- **Submission:** [#2222996226](https://leetcode.com/submissions/detail/2222996226/) — Accepted (`1046 / 1046 testcases passed`)
- **Solved At:** Dec 23, 2026 09:41 IST (`2026-12-23T04:11:36Z`)
- **Runtime:** 1 ms (Beats 100.00%)
- **Memory:** 42.19 MB (Beats 45.24%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int reverse(int a) {
        int b = 0;
        while (a != 0) {
            int c = a % 10;
            a /= 10;
            if (b > Integer.MAX_VALUE / 10 || (b == Integer.MAX_VALUE / 10 && c > 7)) {
                return 0;
            }
            if (b < Integer.MIN_VALUE / 10 || (b == Integer.MIN_VALUE / 10 && c < -8)) {
                return 0;
            }
            b = b * 10 + c;
        }
        return b;
    }
}
```

## Explanation

### Approach: Pop & Push Digits with 32-Bit Overflow Check
The problem disallows 64-bit integers (`long`), so we extract digits using `% 10` / `/ 10` and verify **before** computing `b * 10 + c` that the result stays within signed 32-bit bounds `[-2147483648, 2147483647]`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Remaining input integer `x` |
| `b` | Reversed result accumulated so far |
| `c` | Popped least-significant digit (`a % 10`, negative for negative `a` in Java) |

### Step-by-Step Walkthrough
1. Start with `b = 0`.
2. While `a != 0`:
   - Pop digit `c = a % 10` and drop it from `a` via `a /= 10`.
   - **Positive overflow guard:** `Integer.MAX_VALUE = 2147483647`, so if `b > 214748364` or (`b == 214748364 && c > 7`), return `0`.
   - **Negative overflow guard:** `Integer.MIN_VALUE = -2147483648`, so if `b < -214748364` or (`b == -214748364 && c < -8`), return `0`.
   - Push digit: `b = b * 10 + c`.
3. Return `b`.

### Edge Cases
- **Trailing zeros** (`120` → `21`): naturally dropped.
- **Negative input** (`-123` → `-321`): Java's remainder preserves sign (`-123 % 10 == -3`), so no separate sign flag is needed.
- **`Integer.MIN_VALUE` (`-2147483648`)**: safely caught by the negative overflow check and returns `0`.

### Complexity Analysis
- **Time Complexity:** $O(\log_{10} |x|)$ — at most 10 iterations for a 32-bit int.
- **Space Complexity:** $O(1)$ — constant scalar variables.
