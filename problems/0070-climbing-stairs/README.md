# 70. Climbing Stairs

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Space-optimized Fibonacci dynamic programming with two rolling integers
- **Problem Link:** https://leetcode.com/problems/climbing-stairs/
- **Submission:** [#2226692104](https://leetcode.com/problems/climbing-stairs/submissions/2226692104/) — Accepted (`45 / 45 testcases passed`)
- **Solved At:** Dec 28, 2026 19:41
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 41.48 MB (Beats 69.97%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int a = 1;
        int b = 2;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
```

## Explanation

### Approach: Rolling-Variable Fibonacci DP

To reach step `i`, you come either from step `i - 1` (1-step climb) or step `i - 2` (2-step climb), giving `ways(i) = ways(i - 1) + ways(i - 2)`. Base cases `n <= 2` return `n` directly. For `n >= 3`, maintain only the last two counts (`a` and `b`) and iterate upward to `n`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `n` | Total number of steps |
| `a` | Ways to reach step `i - 2` (starts at `1`) |
| `b` | Ways to reach step `i - 1` (starts at `2`) |
| `i` | Current step index (`3..n`) |
| `c` | Ways to reach step `i` (`a + b`) |

### Step-by-Step Walkthrough

For `n = 4`:

- Init: `a = 1, b = 2`.
- `i = 3`: `c = 3`, shift to `a = 2, b = 3`.
- `i = 4`: `c = 5`, shift to `a = 3, b = 5`.
- Returns `5`.

### Edge Cases

- `n = 1`: returns `1`.
- `n = 2`: returns `2`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — single loop from `3` to `n`.
- **Space Complexity:** $O(1)$ — constant rolling variables (`a`, `b`, `c`).
