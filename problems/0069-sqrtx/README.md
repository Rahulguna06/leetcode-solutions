# 69. Sqrt(x)

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Binary search over `[1, x / 2]` using division comparison `m <= x / m` to avoid overflow
- **Problem Link:** https://leetcode.com/problems/sqrtx/
- **Submission:** [#2226691572](https://leetcode.com/problems/sqrtx/submissions/2226691572/) — Accepted (`1019 / 1019 testcases passed`)
- **Solved At:** Dec 28, 2026 19:40
- **Runtime:** 2 ms (Beats 98.47%)
- **Memory:** 42.48 MB (Beats 5.15%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }
        int l = 1;
        int r = x / 2;
        int a = 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (m <= x / m) {
                a = m;
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return a;
    }
}
```

## Explanation

### Approach: Overflow-Safe Binary Search

For `x < 2`, `sqrt(x)` equals `x` itself. For `x >= 2`, the floor square root lies in `[1, x / 2]`. Binary search checks `m <= x / m` rather than `m * m <= x` to prevent 32-bit signed integer overflow. Whenever the condition holds, record `a = m` and search higher; otherwise search lower.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `x` | Non-negative input integer |
| `l` | Lower search boundary |
| `r` | Upper search boundary |
| `a` | Best valid floor square root found so far |
| `m` | Midpoint candidate `l + (r - l) / 2` |

### Step-by-Step Walkthrough

For `x = 8`:

- Search range `[1, 4]`, `a = 1`.
- `m = 2`: `2 <= 8 / 2` (4) -> `a = 2, l = 3`.
- `m = 3`: `3 <= 8 / 3` (2) is false -> `r = 2`.
- Loop ends; returns `2`.

### Edge Cases

- `x = 0` or `x = 1`: handled immediately by `if (x < 2) return x;`.
- `x = 2147483647` (`Integer.MAX_VALUE`): `m <= x / m` avoids overflow and returns `46340`.

### Complexity Analysis

- **Time Complexity:** $O(\log x)$ — halves the search interval each iteration.
- **Space Complexity:** $O(1)$ — uses only integer variables.
