# 40. Combination Sum II

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sorted backtracking skipping duplicates at the same recursion level
- **Problem Link:** https://leetcode.com/problems/combination-sum-ii/
- **Submission:** [#2223010203](https://leetcode.com/problems/combination-sum-ii/submissions/2223010203/) — Accepted (`176 / 176 testcases passed`)
- **Solved At:** Dec 23, 2026 10:04 IST (`2026-12-23T04:34:48Z`)
- **Runtime:** 6 ms (Beats 85.82%)
- **Memory:** 44.77 MB (Beats 47.59%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> combinationSum2(int[] a, int b) {
        java.util.Arrays.sort(a);
        List<List<Integer>> c = new java.util.ArrayList<>();
        go(a, b, 0, new java.util.ArrayList<>(), c);
        return c;
    }

    private void go(int[] a, int b, int c, List<Integer> d, List<List<Integer>> e) {
        if (b == 0) {
            e.add(new java.util.ArrayList<>(d));
            return;
        }
        for (int f = c; f < a.length; f++) {
            if (f > c && a[f] == a[f - 1]) {
                continue;
            }
            if (a[f] > b) {
                break;
            }
            d.add(a[f]);
            go(a, b - a[f], f + 1, d, e);
            d.remove(d.size() - 1);
        }
    }
}
```

## Explanation

### Approach: Sorted Backtracking Skipping Duplicates at the Same Recursion Level
Sort `a` ascending so identical values sit adjacently and pruning `a[f] > b` terminates the loop early. Use each element at most once by passing `f + 1` into the recursive call, and skip repeated candidates at the same recursion level via `if (f > c && a[f] == a[f - 1]) continue` while still allowing duplicate values across different depths.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`candidates`, may contain duplicates), sorted ascending |
| `b` | Target sum in `combinationSum2`; remaining target sum in `go` |
| `c` | Output list in `combinationSum2`; starting candidate index for the current depth in `go` |
| `d` | Current partial combination list in `go` |
| `e` | Output `List<List<Integer>>` accumulating unique combinations in `go` |
| `f` | Loop index traversing candidates from `c` to `a.length - 1` |

### Step-by-Step Walkthrough
1. Sort `a` ascending via `java.util.Arrays.sort(a)` and initialize result list `c`.
2. Call `go(a, b, 0, new java.util.ArrayList<>(), c)`:
   - Base case: when `b == 0`, add a copy `new java.util.ArrayList<>(d)` to `e` and return.
   - For `f` from `c` to `a.length - 1`:
     - If `f > c && a[f] == a[f - 1]`, `continue` to skip choosing the same value twice at this depth.
     - If `a[f] > b`, `break` because remaining values are non-decreasing.
     - Append `a[f]` to `d`, recurse with `b - a[f]` and next index `f + 1`, then pop the last element.
3. Return `c`.

### Edge Cases
- **All elements identical (e.g., `[1, 1, 1, ...]`, `b = 2`):** picks `1` at depth 0 (`f == c`) and another `1` at depth 1 (`f == c`), yielding `[1, 1]` exactly once.
- **Total sum smaller than target:** never reaches `b == 0`, returning `[]`.
- **Single-element exact match:** hits base case immediately and returns `[[target]]`.

### Complexity Analysis
- **Time Complexity:** $O(2^n)$ worst case — each element is either included or skipped, with duplicate pruning and sorted cutoff reducing explored branches substantially.
- **Space Complexity:** $O(n)$ — recursion stack and path buffer `d` (excluding the output list `c`).
