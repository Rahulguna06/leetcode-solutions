# 78. Subsets

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Iterative subset expansion (start with empty set and clone existing subsets with each new element)
- **Problem Link:** https://leetcode.com/problems/subsets/
- **Submission:** [#2229260947](https://leetcode.com/problems/subsets/submissions/2229260947/) — Accepted (`10 / 10 testcases passed`)
- **Solved At:** Jan 01, 2027 11:55
- **Runtime:** 1 ms (Beats 98.76%)
- **Memory:** 44.32 MB (Beats 9.01%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> subsets(int[] a) {
        List<List<Integer>> b = new ArrayList<>();
        b.add(new ArrayList<>());
        for (int c : a) {
            int d = b.size();
            for (int e = 0; e < d; e++) {
                List<Integer> f = new ArrayList<>(b.get(e));
                f.add(c);
                b.add(f);
            }
        }
        return b;
    }
}
```

## Explanation

### Approach: Iterative Cascading Expansion

Begin with `b = [[]]`. For each element `c` in `a`, record the current count `d = b.size()`, then clone each existing subset `b.get(e)` (`0 <= e < d`), append `c`, and add the new subset to `b`. Caching `d` before the inner loop ensures newly appended subsets are not re-processed in the same iteration.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input array of unique integers (`nums`) |
| `b` | Result list holding all subsets generated so far |
| `c` | Current element from `a` being incorporated |
| `d` | Snapshot of `b.size()` before expanding with `c` |
| `e` | Index iterating over existing subsets in `b` |
| `f` | New subset copy formed by appending `c` to `b.get(e)` |

### Step-by-Step Walkthrough

For `a = [1, 2, 3]`:

- Init: `b = [[]]`.
- `c = 1` (`d = 1`): appends `[1]` -> `[[], [1]]`.
- `c = 2` (`d = 2`): appends `[2]`, `[1,2]` -> `[[], [1], [2], [1,2]]`.
- `c = 3` (`d = 4`): appends `[3]`, `[1,3]`, `[2,3]`, `[1,2,3]`.
- Returns all `2³ = 8` subsets.

### Edge Cases

- Single element `a = [0]`: returns `[[], [0]]`.
- Negative numbers: handled identically since elements are copied directly without indexing or sign assumptions.

### Complexity Analysis

- **Time Complexity:** $O(n \cdot 2^n)$ — generates `2ⁿ` subsets, copying up to length `n` each.
- **Space Complexity:** $O(n)$ — auxiliary temporary list `f` per copy (excluding output storage).
