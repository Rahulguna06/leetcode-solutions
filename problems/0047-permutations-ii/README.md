# 47. Permutations II

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sorted backtracking with duplicate pruning (`!c[e - 1]`)
- **Problem Link:** https://leetcode.com/problems/permutations-ii/
- **Submission:** [#2223013721](https://leetcode.com/problems/permutations-ii/submissions/2223013721/) — Accepted (`33 / 33 testcases passed`)
- **Solved At:** Dec 23, 2026 10:11 IST (`2026-12-23T04:41:04Z`)
- **Runtime:** 3 ms (Beats 96.48%)
- **Memory:** 46.28 MB (Beats 41.06%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> permuteUnique(int[] a) {
        Arrays.sort(a);
        List<List<Integer>> b = new ArrayList<>();
        boolean[] c = new boolean[a.length];
        List<Integer> d = new ArrayList<>();
        dfs(a, c, d, b);
        return b;
    }

    private void dfs(int[] a, boolean[] c, List<Integer> d, List<List<Integer>> b) {
        if (d.size() == a.length) {
            b.add(new ArrayList<>(d));
            return;
        }
        for (int e = 0; e < a.length; e++) {
            if (c[e]) {
                continue;
            }
            if (e > 0 && a[e] == a[e - 1] && !c[e - 1]) {
                continue;
            }
            c[e] = true;
            d.add(a[e]);
            dfs(a, c, d, b);
            d.remove(d.size() - 1);
            c[e] = false;
        }
    }
}
```

## Explanation

### Approach: Sorted Backtracking with Duplicate Pruning (`!c[e - 1]`)
Sort `a` ascending so equal elements are adjacent, then run backtracking DFS with visited flags `c`. Skipping `e` whenever `e > 0 && a[e] == a[e - 1] && !c[e - 1]` enforces a canonical order among identical values: an identical element may only be placed after its preceding twin is already active in the current path (`c[e - 1] == true`), eliminating all duplicate permutations without a `Set`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array (`nums`, may contain duplicates), sorted ascending |
| `b` | Output `List<List<Integer>>` storing unique permutations |
| `c` | Boolean visited array marking indices currently used in `d` |
| `d` | Current partial permutation list |
| `e` | Loop index traversing `0` through `a.length - 1` in `dfs` |

### Step-by-Step Walkthrough
1. Sort `a` ascending via `Arrays.sort(a)`.
2. Initialize result list `b`, visited array `c = new boolean[a.length]`, and path list `d`.
3. Call `dfs(a, c, d, b)`:
   - Base case: when `d.size() == a.length`, add `new ArrayList<>(d)` to `b` and return.
   - For each `e` from `0` to `a.length - 1`:
     - Skip if `c[e]` is already `true`.
     - Skip if `e > 0 && a[e] == a[e - 1] && !c[e - 1]` (avoids starting a duplicate branch with an equal value whose previous copy was not chosen at an earlier depth).
     - Mark `c[e] = true`, append `a[e]` to `d`, recurse, remove the last element, and reset `c[e] = false`.
4. Return `b`.

### Edge Cases
- **All elements identical (e.g., `[1, 1, 1]`):** only one branch passes the pruning rule, returning `[[1, 1, 1]]`.
- **All elements distinct:** duplicate guard never triggers, matching standard permutations.
- **Negative duplicates (e.g., `[-1, 2, -1]`):** sorting places `-1` values together so pruning works identically.

### Complexity Analysis
- **Time Complexity:** $O(n \cdot n!)$ worst case — tight upper bound when all elements are distinct; sorting takes $O(n \log n)$ and duplicate pruning skips redundant subtrees.
- **Space Complexity:** $O(n)$ auxiliary — recursion depth, visited array `c`, and path list `d` (excluding the output list `b`).
