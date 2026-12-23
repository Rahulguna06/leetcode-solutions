# 1. Two Sum

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Single-pass HashMap complement lookup
- **Problem Link:** https://leetcode.com/problems/two-sum/
- **Submission:** [#2222993221](https://leetcode.com/submissions/detail/2222993221/) — Accepted (`66 / 66 testcases passed`)
- **Solved At:** Dec 23, 2026 09:36 IST (`2026-12-23T04:06:03Z`)
- **Runtime:** 2 ms (Beats 99.36%)
- **Memory:** 46.75 MB (Beats 24.79%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int[] twoSum(int[] a, int b) {
        java.util.Map<Integer, Integer> c = new java.util.HashMap<>();
        for (int d = 0; d < a.length; d++) {
            int e = b - a[d];
            if (c.containsKey(e)) {
                return new int[]{c.get(e), d};
            }
            c.put(a[d], d);
        }
        return new int[]{};
    }
}
```

## Explanation

### Approach: Single-Pass Hash Map
Instead of checking every pair `(i, j)` in $O(n^2)$, iterate once through the array and store each value's index in a hash map. At each index, compute the needed complement `target - nums[i]`. If that complement is already in the map, we immediately have the two indices.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array `nums` |
| `b` | Target sum `target` |
| `c` | `HashMap<Integer, Integer>` mapping value → index seen so far |
| `d` | Current loop index |
| `e` | Complement needed (`b - a[d]`) |

### Step-by-Step Walkthrough
1. Create an empty `HashMap` `c` to store previously visited numbers and their indices.
2. Loop `d` from `0` to `a.length - 1`.
3. Compute `e = b - a[d]`.
4. Check `c.containsKey(e)` **before** inserting `a[d]` — this guarantees we never reuse the same element twice (e.g., `nums = [3, 2, 4], target = 6` won't pair `3` with itself).
5. If found, return `{c.get(e), d}` (the earlier index and the current index).
6. Otherwise store `c.put(a[d], d)` and continue.
7. Return an empty array `{}` as a fallback if no pair exists.

### Edge Cases
- **Duplicate values** (e.g., `[3, 3], target = 6`): the first `3` is inserted at index `0`; when processing index `1`, `e = 3` hits index `0` and returns `[0, 1]`.
- **Negative numbers / zeros**: handled naturally by arithmetic subtraction and `HashMap` keys.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single loop with $O(1)$ average hash map lookup/insert.
- **Space Complexity:** $O(n)$ — at most `n` entries stored in `c`.
