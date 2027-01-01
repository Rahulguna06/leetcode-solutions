# 41. First Missing Positive

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** In-place cyclic sort placing each `v` at index `v - 1`
- **Problem Link:** https://leetcode.com/problems/first-missing-positive/
- **Submission:** [#2223010875](https://leetcode.com/problems/first-missing-positive/submissions/2223010875/) — Accepted (`183 / 183 testcases passed`)
- **Solved At:** Dec 23, 2026 10:06 IST (`2026-12-23T04:36:00Z`)
- **Runtime:** 2 ms (Beats 87.50%)
- **Memory:** 85.18 MB (Beats 73.63%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int firstMissingPositive(int[] a) {
        int b = a.length;
        for (int c = 0; c < b; c++) {
            while (a[c] > 0 && a[c] <= b && a[a[c] - 1] != a[c]) {
                int d = a[a[c] - 1];
                a[a[c] - 1] = a[c];
                a[c] = d;
            }
        }
        for (int e = 0; e < b; e++) {
            if (a[e] != e + 1) {
                return e + 1;
            }
        }
        return b + 1;
    }
}
```

## Explanation

### Approach: In-Place Cyclic Sort Placing Each `v` at Index `v - 1`
For an array of length `b`, the smallest missing positive integer must lie in `[1, b + 1]`. Use the array itself as a hash table: while `a[c]` is in `[1, b]` and not already sitting at its home index `a[c] - 1` (checking `a[a[c] - 1] != a[c]` prevents infinite loops on duplicates), swap `a[c]` into index `a[c] - 1`. Then scan from left to right and return the first `e + 1` where `a[e] != e + 1`, or `b + 1` if all `1..b` are present.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`), rearranged in-place |
| `b` | Array length `a.length` |
| `c` | First-pass index swapping in-range values to their home slots |
| `d` | Temporary integer holding `a[a[c] - 1]` during each swap |
| `e` | Second-pass scan index locating the first missing positive `e + 1` |

### Step-by-Step Walkthrough
1. Let `b = a.length`.
2. For each index `c` from `0` to `b - 1`:
   - While `a[c] > 0 && a[c] <= b && a[a[c] - 1] != a[c]`, swap `a[c]` with `a[a[c] - 1]` using temporary `d`.
3. For each index `e` from `0` to `b - 1`:
   - If `a[e] != e + 1`, return `e + 1`.
4. If every slot `0..b - 1` holds `1..b`, return `b + 1`.

### Edge Cases
- **Contains `1..b` in arbitrary order (e.g., `[3, 1, 2]`):** cyclic sort yields `[1, 2, 3]` and returns `4` (`b + 1`).
- **Duplicate values (e.g., `[1, 1]`):** the guard `a[a[c] - 1] != a[c]` stops swapping once index `0` already holds `1`, avoiding an infinite loop.
- **All non-positive or out-of-range values (e.g., `[-5, 0, 100]`):** no swaps occur; index `0` fails `a[0] != 1` and returns `1`.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — each swap places at least one element into its final home index, so at most $n$ swaps occur across the entire first pass.
- **Space Complexity:** $O(1)$ auxiliary — sorting is performed in-place using only scalar indices.
