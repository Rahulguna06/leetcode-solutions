# 18. 4Sum

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sort + two nested anchors with duplicate-skipping two pointers and `long` sum
- **Problem Link:** https://leetcode.com/problems/4sum/
- **Submission:** [#2223000198](https://leetcode.com/problems/4sum/submissions/2223000198/) — Accepted (`295 / 295 testcases passed`)
- **Solved At:** Dec 23, 2026 09:48 IST (`2026-12-23T04:18:34Z`)
- **Runtime:** 21 ms (Beats 41.70%)
- **Memory:** 45.24 MB (Beats 59.50%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> fourSum(int[] a, int b) {
        java.util.Arrays.sort(a);
        List<List<Integer>> c = new java.util.ArrayList<>();
        int d = a.length;
        for (int e = 0; e < d - 3; e++) {
            if (e > 0 && a[e] == a[e - 1]) {
                continue;
            }
            for (int f = e + 1; f < d - 2; f++) {
                if (f > e + 1 && a[f] == a[f - 1]) {
                    continue;
                }
                int g = f + 1;
                int h = d - 1;
                while (g < h) {
                    long i = (long) a[e] + a[f] + a[g] + a[h];
                    if (i == b) {
                        c.add(java.util.Arrays.asList(a[e], a[f], a[g], a[h]));
                        while (g < h && a[g] == a[g + 1]) {
                            g++;
                        }
                        while (g < h && a[h] == a[h - 1]) {
                            h--;
                        }
                        g++;
                        h--;
                    } else if (i < b) {
                        g++;
                    } else {
                        h--;
                    }
                }
            }
        }
        return c;
    }
}
```

## Explanation

### Approach: Sort + Two Nested Anchors with Duplicate-Skipping Two Pointers and `long` Sum
Sort array `a` ascending so duplicate values are adjacent and the inner pair sum responds monotonically to pointer moves. Fix two outer anchor indices `e` and `f` (skipping duplicates at each level), then sweep converging pointers `g` and `h` inward using a 64-bit `long` sum `i` to avoid 32-bit overflow. Whenever `i == b`, record the quadruplet and advance both pointers past duplicates.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`), sorted in-place |
| `b` | Target sum (`target`) |
| `c` | Output `List<List<Integer>>` storing unique quadruplets |
| `d` | Array length `a.length` |
| `e` | First outer anchor index (`0` to `d - 4`) |
| `f` | Second anchor index (`e + 1` to `d - 3`) |
| `g` | Left two-pointer index starting at `f + 1` |
| `h` | Right two-pointer index starting at `d - 1` |
| `i` | Current quadruplet sum computed as `long` to prevent overflow |

### Step-by-Step Walkthrough
1. Sort `a` ascending via `java.util.Arrays.sort(a)` and initialize result list `c` and length `d = a.length`.
2. Loop `e` from `0` to `d - 4`; if `e > 0 && a[e] == a[e - 1]`, skip duplicate first anchor.
3. Loop `f` from `e + 1` to `d - 3`; if `f > e + 1 && a[f] == a[f - 1]`, skip duplicate second anchor.
4. Initialize `g = f + 1` and `h = d - 1`.
5. While `g < h`:
   - Compute `long i = (long) a[e] + a[f] + a[g] + a[h]`.
   - If `i == b`: append `[a[e], a[f], a[g], a[h]]` to `c`, skip adjacent duplicates on `g` and `h`, then do `g++` and `h--`.
   - Else if `i < b`: increment `g` to raise the sum.
   - Else: decrement `h` to lower the sum.
6. Return `c`.

### Edge Cases
- **Fewer than 4 elements:** outer loop condition `e < d - 3` does not execute, returning `[]`.
- **32-bit integer overflow (e.g., `[1000000000, 1000000000, 1000000000, 1000000000]`):** casting the first operand to `long` ensures all additions happen in 64-bit arithmetic.
- **All identical elements / many duplicates:** duplicate guards on `e`, `f`, `g`, and `h` guarantee only unique quadruplets are emitted.

### Complexity Analysis
- **Time Complexity:** $O(n^3)$ — sorting takes $O(n \log n)$, followed by two nested anchor loops and a linear two-pointer scan.
- **Space Complexity:** $O(1)$ auxiliary (ignoring the sorting stack space and the output list `c`).
