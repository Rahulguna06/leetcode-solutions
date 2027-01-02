# 77. Combinations

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Backtracking with upper-bound pruning so enough numbers remain to complete each combination
- **Problem Link:** https://leetcode.com/problems/combinations/
- **Submission:** [#2229260454](https://leetcode.com/problems/combinations/submissions/2229260454/) — Accepted (`27 / 27 testcases passed`)
- **Solved At:** Jan 01, 2027 11:54
- **Runtime:** 13 ms (Beats 99.12%)
- **Memory:** 97.66 MB (Beats 25.89%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<Integer>> combine(int a, int b) {
        List<List<Integer>> c = new ArrayList<>();
        d(1, a, b, new ArrayList<>(), c);
        return c;
    }

    private void d(int e, int f, int g, List<Integer> h, List<List<Integer>> i) {
        if (g == 0) {
            i.add(new ArrayList<>(h));
            return;
        }
        int j = f - g + 1;
        for (int k = e; k <= j; k++) {
            h.add(k);
            d(k + 1, f, g - 1, h, i);
            h.remove(h.size() - 1);
        }
    }
}
```

## Explanation

### Approach: Pruned Backtracking

Generate combinations in strictly ascending order by passing the next starting integer `e` and remaining slots `g`. When `g == 0`, snapshot the current list `h` into result `i`. Crucially, prune the loop upper bound to `j = f - g + 1`: any starting value larger than `j` cannot supply `g` distinct numbers from `[k, f]`.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Upper bound `n` (`1..n`) |
| `b` | Target combination size `k` |
| `c` | Output list of all combinations |
| `d` | Recursive backtracking helper |
| `e` | Next candidate integer to consider (`start`) |
| `f` | Upper bound `n` inside helper `d` |
| `g` | Number of elements still needed (`remaining`) |
| `h` | Current partial combination path |
| `i` | Accumulator list of completed combinations |
| `j` | Pruned maximum value for the current position (`f - g + 1`) |
| `k` | Loop variable trying candidate values in `[e, j]` |

### Step-by-Step Walkthrough

For `a = 4, b = 2`:

- `d(1, 4, 2, [], c)`: `j = 4 - 2 + 1 = 3`, tries `k = 1, 2, 3`.
- `k = 1`: `h = [1]`, `d(2, 4, 1)` (`j = 4`) appends `[1,2]`, `[1,3]`, `[1,4]`.
- `k = 2`: `h = [2]`, `d(3, 4, 1)` (`j = 4`) appends `[2,3]`, `[2,4]`.
- `k = 3`: `h = [3]`, `d(4, 4, 1)` (`j = 4`) appends `[3,4]`.
- Returns `[[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]`.

### Edge Cases

- `a == b`: `j` forces picking every remaining integer in order, producing the single combination `[1, 2, ..., a]`.
- `b == 1`: top call loops `k = 1..a` and produces `[[1], [2], ..., [a]]`.

### Complexity Analysis

- **Time Complexity:** $O(\binom{a}{b} \cdot b)$ — outputs $\binom{a}{b}$ combinations, copying length `b` for each.
- **Space Complexity:** $O(b)$ — auxiliary recursion depth and current buffer `h` (excluding output storage).
