# 53. Maximum Subarray

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Kadane's algorithm
- **Problem Link:** https://leetcode.com/problems/maximum-subarray/
- **Submission:** [#2226683026](https://leetcode.com/problems/maximum-subarray/submissions/2226683026/) — Accepted (`210 / 210 testcases passed`)
- **Solved At:** Dec 28, 2026 19:29 IST (`2026-12-28T13:59:24Z`)
- **Runtime:** 1 ms (Beats 100.00%)
- **Memory:** 76.76 MB (Beats 44.37%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int maxSubArray(int[] a) {
        int c = a[0];
        int m = a[0];
        for (int i = 1; i < a.length; i++) {
            c = Math.max(a[i], c + a[i]);
            m = Math.max(m, c);
        }
        return m;
    }
}
```

## Explanation

### Approach: Kadane's Algorithm

A contiguous subarray ending at index `i` either starts fresh at `a[i]` or extends the best subarray ending at `i - 1`. At each step, we compute the maximum subarray sum ending at `i` (`c = Math.max(a[i], c + a[i])`) and update the global maximum (`m = Math.max(m, c)`).

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input integer array (`nums`) |
| `c` | Maximum subarray sum ending at the current index |
| `m` | Overall maximum subarray sum seen so far |
| `i` | Loop index iterating from `1` to `a.length - 1` |

### Step-by-Step Walkthrough

For `a = [-2, 1, -3, 4, -1, 2, 1, -5, 4]`:

- Init: `c = -2`, `m = -2`
- `i = 1` (`1`): `c = max(1, -1) = 1`, `m = 1`
- `i = 2` (`-3`): `c = max(-3, -2) = -2`, `m = 1`
- `i = 3` (`4`): `c = max(4, 2) = 4`, `m = 4`
- `i = 4` (`-1`): `c = max(-1, 3) = 3`, `m = 4`
- `i = 5` (`2`): `c = max(2, 5) = 5`, `m = 5`
- `i = 6` (`1`): `c = max(1, 6) = 6`, `m = 6`
- `i = 7` (`-5`): `c = max(-5, 1) = 1`, `m = 6`
- `i = 8` (`4`): `c = max(4, 5) = 5`, `m = 6`
- Returns `6` (subarray `[4, -1, 2, 1]`).

### Edge Cases

- Single-element array (e.g., `[5]` or `[-3]`): loop does not execute; returns `a[0]`.
- All negative elements (e.g., `[-5, -2, -8]`): initializing `c = a[0]` and `m = a[0]` avoids returning `0` and correctly returns `-2`.
- All positive elements: extends continuously across the whole array and returns the total sum.
- Zeroes mixed with negatives: `0` starts a new subarray and beats negative sums.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — single linear pass over the array of length $n$.
- **Space Complexity:** $O(1)$ — only constant scalar variables (`c`, `m`, `i`) are used.
