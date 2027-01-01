# 50. Pow(x, n)

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Iterative binary exponentiation with `long` exponent, inverting once at the end for precision
- **Problem Link:** https://leetcode.com/problems/powx-n/
- **Submission:** [#2223014717](https://leetcode.com/problems/powx-n/submissions/2223014717/) — Accepted (`309 / 309 testcases passed`)
- **Solved At:** Dec 23, 2026 10:12 IST (`2026-12-23T04:42:53Z`)
- **Runtime:** 1 ms (Beats 97.12%)
- **Memory:** 47.63 MB (Beats 32.00%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public double myPow(double a, int b) {
        long c = b;
        if (c < 0) {
            c = -c;
        }
        double d = 1.0;
        while (c > 0) {
            if ((c & 1L) == 1L) {
                d *= a;
            }
            a *= a;
            c >>= 1;
        }
        return b < 0 ? 1.0 / d : d;
    }
}
```

## Explanation

### Approach: Iterative Binary Exponentiation with `long` Exponent, Inverting Once at the End
Promote exponent `b` to `long c` before negating so `Integer.MIN_VALUE` (`-2147483648`) cannot overflow. Compute `a^|b|` by squaring base `a` and shifting `c` right one bit per step, multiplying into accumulator `d` whenever the lowest bit is `1`. Only at the very end, if `b < 0`, return `1.0 / d` to avoid rounding drift from inverting `a` early.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Floating-point base (`x`), squared on each iteration |
| `b` | Original signed 32-bit integer exponent (`n`) |
| `c` | Non-negative 64-bit `long` copy of `\|b\|` |
| `d` | Accumulated positive power result (initialized to `1.0`) |

### Step-by-Step Walkthrough
1. Copy `b` into `long c`; if `c < 0`, negate `c = -c` safely in 64-bit arithmetic.
2. Initialize `d = 1.0`.
3. While `c > 0`:
   - If `(c & 1L) == 1L`, multiply `d *= a`.
   - Square `a *= a` and shift `c >>= 1`.
4. Return `b < 0 ? 1.0 / d : d`.

### Edge Cases
- **Minimum 32-bit exponent (`b = -2147483648`):** widening to `long` prevents `-b` overflow.
- **Zero exponent (`b = 0`):** loop skips and returns `1.0`.
- **Negative exponent with fractional base:** inverting `d` once at the end preserves IEEE-754 precision.

### Complexity Analysis
- **Time Complexity:** $O(\log |n|)$ — halves the exponent `c` on every iteration (at most 32 iterations).
- **Space Complexity:** $O(1)$ — iterative loop with constant scalar variables.
