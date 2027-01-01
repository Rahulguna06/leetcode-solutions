# 46. Permutations

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Backtracking DFS with boolean visited array
- **Problem Link:** https://leetcode.com/problems/permutations/
- **Submission:** [#2223013266](https://leetcode.com/problems/permutations/submissions/2223013266/) — Accepted (`26 / 26 testcases passed`)
- **Solved At:** Dec 23, 2026 10:10 IST (`2026-12-23T04:40:16Z`)
- **Runtime:** 1 ms (Beats 89.93%)
- **Memory:** 44.83 MB (Beats 74.88%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> permute(int[] a) {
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
            if (!c[e]) {
                c[e] = true;
                d.add(a[e]);
                dfs(a, c, d, b);
                d.remove(d.size() - 1);
                c[e] = false;
            }
        }
    }
}
```

## Explanation

### Approach: Backtracking DFS with Boolean Visited Array
Build each permutation one slot at a time in list `d`, tracking already-used indices via boolean array `c`. Whenever `d.size() == a.length`, snapshot a copy of `d` into result list `b`. Otherwise iterate through every unused index `e`, mark it used, append `a[e]`, recurse, and undo both choices upon returning.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input integer array of distinct values (`nums`) |
| `b` | Output `List<List<Integer>>` storing all generated permutations |
| `c` | Boolean visited array tracking elements currently in `d` |
| `d` | Current partial permutation list |
| `e` | Loop index traversing `0` through `a.length - 1` in `dfs` |

### Step-by-Step Walkthrough
1. Allocate result list `b`, visited flags `c = new boolean[a.length]`, and current path `d`.
2. Call `dfs(a, c, d, b)`:
   - Base case: if `d.size() == a.length`, append `new ArrayList<>(d)` to `b` and return.
   - For `e` from `0` to `a.length - 1`: if `!c[e]`, mark `c[e] = true`, add `a[e]` to `d`, recurse, remove the last element from `d`, and reset `c[e] = false`.
3. Return `b`.

### Edge Cases
- **Single-element array (e.g., `[1]`):** returns `[[1]]`.
- **Negative values:** indexing is tracked via boolean array `c` rather than element values, so negatives work identically.
- **Maximum length (`n = 6`):** generates `6! = 720` distinct permutations cleanly.

### Complexity Analysis
- **Time Complexity:** $O(n \cdot n!)$ — $n!$ permutations generated, each copied in $O(n)$ time.
- **Space Complexity:** $O(n)$ auxiliary — recursion depth, visited array `c`, and path list `d` (excluding the $O(n \cdot n!)$ output list `b`).
