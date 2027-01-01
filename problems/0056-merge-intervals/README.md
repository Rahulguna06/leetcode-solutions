# 56. Merge Intervals

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sort by start coordinate and greedily merge overlapping intervals
- **Problem Link:** https://leetcode.com/problems/merge-intervals/
- **Submission:** [#2226685475](https://leetcode.com/problems/merge-intervals/submissions/2226685475/) — Accepted (`172 / 172 testcases passed`)
- **Solved At:** Dec 28, 2026 19:32 IST (`2026-12-28T14:02:40Z`)
- **Runtime:** 8 ms (Beats 92.50%)
- **Memory:** 48.74 MB (Beats 23.94%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int[][] merge(int[][] a) {
        Arrays.sort(a, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> r = new ArrayList<>();
        int s = a[0][0];
        int e = a[0][1];
        for (int i = 1; i < a.length; i++) {
            if (a[i][0] <= e) {
                e = Math.max(e, a[i][1]);
            } else {
                r.add(new int[]{s, e});
                s = a[i][0];
                e = a[i][1];
            }
        }
        r.add(new int[]{s, e});
        return r.toArray(new int[r.size()][]);
    }
}
```

## Explanation

### Approach: Sort and Greedy Merge

Sorting the intervals by their start time places any potentially overlapping intervals next to each other. We keep the currently open merged interval `[s, e]`: if the next interval starts at or before `e`, we extend `e = Math.max(e, a[i][1])`; otherwise we flush `[s, e]` to `r` and start a new interval.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input array of intervals `[start, end]` |
| `x`, `y` | Comparator interval parameters used when sorting by start |
| `r` | Output list of merged intervals |
| `s` | Start coordinate of the current active merged interval |
| `e` | End coordinate of the current active merged interval |
| `i` | Loop index scanning from `1` to `a.length - 1` |

### Step-by-Step Walkthrough

For `a = [[1, 3], [2, 6], [8, 10], [15, 18]]`:

- Sorted order is already `[[1, 3], [2, 6], [8, 10], [15, 18]]`.
- Init: `s = 1`, `e = 3`
- `i = 1` (`[2, 6]`): `2 <= 3` -> merge: `e = max(3, 6) = 6`
- `i = 2` (`[8, 10]`): `8 > 6` -> add `[1, 6]`; `s = 8, e = 10`
- `i = 3` (`[15, 18]`): `15 > 10` -> add `[8, 10]`; `s = 15, e = 18`
- Final flush: add `[15, 18]`
- Returns `[[1, 6], [8, 10], [15, 18]]`.

### Edge Cases

- Single interval: loop does not run; final flush returns that single interval.
- Touching intervals (e.g., `[1, 4], [4, 5]`): `a[i][0] <= e` merges them into `[1, 5]`.
- Fully contained interval (e.g., `[1, 10], [2, 5]`): `Math.max(e, a[i][1])` keeps `e = 10`.
- Unsorted input: sorting with `Integer.compare(x[0], y[0])` avoids integer subtraction overflow.

### Complexity Analysis

- **Time Complexity:** $O(n \log n)$ — dominated by sorting $n$ intervals, followed by an $O(n)$ merge pass.
- **Space Complexity:** $O(n)$ — for the output list (plus Java's TimSort auxiliary space).
