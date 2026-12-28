# 29. Divide Two Integers

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Bitwise long division using `long` shifts (no `*`, `/`, or `%`)
- **Problem Link:** https://leetcode.com/problems/divide-two-integers/
- **Submission:** [#2223005696](https://leetcode.com/problems/divide-two-integers/submissions/2223005696/) — Accepted (`994 / 994 testcases passed`)
- **Solved At:** Dec 23, 2026 09:57 IST (`2026-12-23T04:27:30Z`)
- **Runtime:** 1 ms (Beats 100.00%)
- **Memory:** 41.89 MB (Beats 90.36%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int divide(int a, int b) {
        if (a == Integer.MIN_VALUE && b == -1) {
            return Integer.MAX_VALUE;
        }
        boolean c = (a < 0) ^ (b < 0);
        long d = Math.abs((long) a);
        long e = Math.abs((long) b);
        long f = 0;
        for (int g = 31; g >= 0; g--) {
            if ((d >> g) >= e) {
                d -= (e << g);
                f += (1L << g);
            }
        }
        return c ? (int) -f : (int) f;
    }
}
```

## Explanation

### Approach: Bitwise Long Division Using `long` Shifts
Compute the integer quotient bit-by-bit from the most significant bit (`g = 31`) down to `0`. Working with non-negative `long` magnitudes avoids signed 32-bit overflow when taking `Math.abs(Integer.MIN_VALUE)`, and comparing `(d >> g) >= e` avoids overflow when shifting `e` left.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input dividend |
| `b` | Input divisor |
| `c` | Sign flag (`true` iff quotient should be negative, computed via XOR) |
| `d` | Remaining non-negative dividend magnitude as `long` |
| `e` | Non-negative divisor magnitude as `long` |
| `f` | Accumulated unsigned quotient as `long` |
| `g` | Current bit position tested from `31` down to `0` |

### Step-by-Step Walkthrough
1. Handle the sole 32-bit signed overflow case: `Integer.MIN_VALUE / -1` clamps to `Integer.MAX_VALUE`.
2. Determine result sign `c = (a < 0) ^ (b < 0)`.
3. Cast both operands to `long` before calling `Math.abs` to obtain `d` and `e`, and initialize quotient `f = 0`.
4. For each bit position `g` from `31` down to `0`:
   - If `(d >> g) >= e`, then `e * 2^g` fits into `d`.
   - Subtract `d -= (e << g)` and set bit `g` in the quotient via `f += (1L << g)`.
5. Apply sign `c` and cast back to `int`: `c ? (int) -f : (int) f`.

### Edge Cases
- **`Integer.MIN_VALUE / -1`:** explicitly clamped to `Integer.MAX_VALUE` (`2147483647`).
- **`Integer.MIN_VALUE / 1`:** `d = 2147483648L`, `g = 31` sets bit `31` in `f`, and negating returns `-2147483648` (`Integer.MIN_VALUE`).
- **Dividend `0`:** `(d >> g) >= e` is never true; returns `0`.

### Complexity Analysis
- **Time Complexity:** $O(1)$ — runs exactly 32 fixed loop iterations.
- **Space Complexity:** $O(1)$ — uses only scalar primitives.
