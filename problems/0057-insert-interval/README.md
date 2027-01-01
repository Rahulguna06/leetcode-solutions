# 57. Insert Interval

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Three-phase linear scan (before, merge overlapping, after)
- **Problem Link:** https://leetcode.com/problems/insert-interval/
- **Submission:** [#2226685799](https://leetcode.com/problems/insert-interval/submissions/2226685799/) — Accepted (`158 / 158 testcases passed`)
- **Solved At:** Dec 28, 2026 19:33 IST (`2026-12-28T14:03:06Z`)
- **Runtime:** 1 ms (Beats 99.77%)
- **Memory:** 46.88 MB (Beats 7.98%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int[][] insert(int[][] a, int[] b) {
        List<int[]> r = new ArrayList<>();
        int i = 0;
        int n = a.length;
        while (i < n && a[i][1] < b[0]) {
            r.add(a[i]);
            i++;
        }
        int s = b[0];
        int e = b[1];
        while (i < n && a[i][0] <= e) {
            s = Math.min(s, a[i][0]);
            e = Math.max(e, a[i][1]);
            i++;
        }
        r.add(new int[]{s, e});
        while (i < n) {
            r.add(a[i]);
            i++;
        }
        return r.toArray(new int[r.size()][]);
    }
}
```

## Explanation

### Approach: Three-Phase Linear Scan

Because the input intervals `a` are already sorted and non-overlapping, we handle the insertion in one pass split into three phases:

1. Append all intervals ending strictly before `b[0]`.
2. Merge every overlapping interval (`a[i][0] <= e`) into `[s, e]`, then append `[s, e]`.
3. Append all remaining intervals strictly after the merged range.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input sorted array of non-overlapping intervals |
| `b` | New interval `[start, end]` to insert |
| `r` | Output list of intervals after insertion |
| `i` | Current index pointer across all three phases |
| `n` | Length of input array `a` |
| `s` | Start coordinate of the merged interval |
| `e` | End coordinate of the merged interval |

### Step-by-Step Walkthrough

For `a = [[1, 3], [6, 9]]`, `b = [2, 5]`:

- Phase 1: `[1, 3]` ends at `3 >= 2` (does not run).
- Phase 2: `s = 2, e = 5`.
  - `i = 0` (`[1, 3]`): `1 <= 5` -> `s = min(2, 1) = 1`, `e = max(5, 3) = 5`, `i -> 1`.
  - `i = 1` (`[6, 9]`): `6 > 5` -> loop ends.
  - Append `[1, 5]`.
- Phase 3: append `[6, 9]`.
- Returns `[[1, 5], [6, 9]]`.

### Edge Cases

- Empty input array `a = []`: phases 1–3 skip loops and return `[[b[0], b[1]]]`.
- New interval belongs strictly at the start or end: phase 2 merges zero existing intervals and inserts `b` intact.
- New interval spans all existing intervals: phase 2 absorbs all of them into one interval.
- Touching boundaries (e.g., `[1, 2]` and `[2, 5]`): merged into `[1, 5]`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — each interval is visited once across the three while loops.
- **Space Complexity:** $O(n)$ — for the output list of intervals.
