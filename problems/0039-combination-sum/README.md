# 39. Combination Sum

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sorted backtracking allowing repeated elements
- **Problem Link:** https://leetcode.com/problems/combination-sum/
- **Submission:** [#2223009816](https://leetcode.com/problems/combination-sum/submissions/2223009816/) — Accepted (`160 / 160 testcases passed`)
- **Solved At:** Dec 23, 2026 10:04 IST (`2026-12-23T04:34:07Z`)
- **Runtime:** 3 ms (Beats 53.79%)
- **Memory:** 45.32 MB (Beats 30.54%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> combinationSum(int[] a, int b) {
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
            if (a[f] > b) {
                break;
            }
            d.add(a[f]);
            go(a, b - a[f], f, d, e);
            d.remove(d.size() - 1);
        }
    }
}
```

## Explanation

### Approach: Sorted Backtracking Allowing Repeated Elements
Sort `a` ascending so that whenever `a[f] > b` (remaining target), all subsequent candidates are also too large and the loop can `break` early. Recurse with index `f` (not `f + 1`) so the same candidate can be reused multiple times while enforcing non-decreasing index order to avoid duplicate permutations.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array of distinct positive integers (`candidates`), sorted ascending |
| `b` | Target sum in `combinationSum`; remaining target sum in `go` |
| `c` | Output list in `combinationSum`; starting candidate index in `go` |
| `d` | Current partial combination list being built in `go` |
| `e` | Output `List<List<Integer>>` accumulating completed combinations in `go` |
| `f` | Loop index traversing candidates from `c` to `a.length - 1` |

### Step-by-Step Walkthrough
1. Sort `a` ascending via `java.util.Arrays.sort(a)` and initialize result list `c`.
2. Invoke `go(a, b, 0, new java.util.ArrayList<>(), c)`:
   - Base case: when `b == 0`, snapshot `new java.util.ArrayList<>(d)` into `e` and return.
   - Iterate `f` from `c` to `a.length - 1`:
     - If `a[f] > b`, `break` because `a` is sorted.
     - Append `a[f]` to `d`, recurse with remaining target `b - a[f]` and the same start index `f` (allowing reuse), then remove the last element to backtrack.
3. Return `c`.

### Edge Cases
- **Smallest candidate exceeds target (e.g., `[2]`, `b = 1`):** breaks on first iteration and returns `[]`.
- **Candidate equals target directly:** reaches `b == 0` in one step and records `[target]`.
- **Multiple copies needed (e.g., `[2, 3, 5]`, `b = 8`):** passing `f` allows `[2, 2, 2, 2]` while preventing permutations like `[2, 3, 3]` and `[3, 2, 3]`.

### Complexity Analysis
- **Time Complexity:** $O(n^{T/M})$ — branching factor up to $n$ candidates and recursion depth at most $T/M$, where $T$ is target and $M$ is the smallest candidate (pruned by sorting).
- **Space Complexity:** $O(T/M)$ — recursion stack and current path list `d` (excluding the output list `c`).
