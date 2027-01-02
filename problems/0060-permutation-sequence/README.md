# 60. Permutation Sequence

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Factorial number system (Lehmer code) selecting each digit directly in `O(n²)`
- **Problem Link:** https://leetcode.com/problems/permutation-sequence/
- **Submission:** [#2226686893](https://leetcode.com/problems/permutation-sequence/submissions/2226686893/) — Accepted (`200 / 200 testcases passed`)
- **Solved At:** Dec 28, 2026 19:34
- **Runtime:** 1 ms (Beats 99.88%)
- **Memory:** 42.18 MB (Beats 83.26%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> l = new ArrayList<>();
        int f = 1;
        for (int i = 1; i <= n; i++) {
            l.add(i);
            f *= i;
        }
        k--;
        StringBuilder b = new StringBuilder();
        for (int i = n; i >= 1; i--) {
            f /= i;
            int p = k / f;
            b.append(l.remove(p));
            k %= f;
        }
        return b.toString();
    }
}
```

## Explanation

### Approach: Factorial Number System

There are `n!` permutations of `1..n`, grouped into `n` blocks of `(n - 1)!` permutations each based on the first digit. Converting `k` to 0-indexed (`k--`), dividing by `(i - 1)!` picks the exact index `p` from the remaining sorted list `l`, removes it, appends it to `b`, and updates `k %= f` for the remaining positions.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `n` | Count of digits `1..n` |
| `k` | 1-indexed (converted to 0-indexed) target permutation rank |
| `l` | Sorted list of unused digits |
| `f` | Current factorial block size (`i!`, then divided by `i` each step) |
| `i` | Loop counter (`1..n` then `n..1`) |
| `b` | `StringBuilder` collecting the output permutation |
| `p` | Index of the next digit to pick from `l` |

### Step-by-Step Walkthrough

For `n = 3, k = 3`:

- Build `l = [1, 2, 3]`, `f = 6`. Decrement `k` to `2`.
- `i = 3`: `f = 2`, `p = 2 / 2 = 1` -> pick `2`, `b = "2"`, `l = [1, 3]`, `k = 0`.
- `i = 2`: `f = 1`, `p = 0 / 1 = 0` -> pick `1`, `b = "21"`, `l = [3]`, `k = 0`.
- `i = 1`: `f = 1`, `p = 0 / 1 = 0` -> pick `3`, `b = "213"`.
- Returns `"213"`.

### Edge Cases

- `n = 1, k = 1`: returns `"1"`.
- `k = n!`: selects the last remaining digit at every step, yielding the descending permutation.

### Complexity Analysis

- **Time Complexity:** $O(n^2)$ — each `ArrayList.remove(p)` shifts up to `O(n)` elements across `n` iterations (`n <= 9`).
- **Space Complexity:** $O(n)$ — list `l` and builder `b` store `n` elements.
