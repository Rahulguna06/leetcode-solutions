# 3. Longest Substring Without Repeating Characters

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sliding window with ASCII last-seen index jump table
- **Problem Link:** https://leetcode.com/problems/longest-substring-without-repeating-characters/
- **Submission:** [#2222994146](https://leetcode.com/submissions/detail/2222994146/) — Accepted (`1036 / 1036 testcases passed`)
- **Solved At:** Dec 23, 2026 09:37 IST (`2026-12-23T04:07:50Z`)
- **Runtime:** 5 ms (Beats 99.98%)
- **Memory:** 47.63 MB (Beats 15.26%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int lengthOfLongestSubstring(String a) {
        int[] b = new int[128];
        int c = 0;
        int d = 0;
        for (int e = 0; e < a.length(); e++) {
            char f = a.charAt(e);
            c = Math.max(c, b[f]);
            d = Math.max(d, e - c + 1);
            b[f] = e + 1;
        }
        return d;
    }
}
```

## Explanation

### Approach: Sliding Window + Last-Seen ASCII Array
Maintain a valid window `[c, e]` containing unique characters. By storing `index + 1` (the **next** safe starting index after each character's last occurrence) in a fixed-size array `int[128]`, the left pointer `c` jumps straight past duplicates without shrinking one step at a time.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string `s` |
| `b` | `int[128]` storing `lastIndex + 1` for each ASCII character (`0` = unseen) |
| `c` | Left boundary of the current unique-character window |
| `d` | Maximum unique substring length found so far |
| `e` | Right boundary (current index) |
| `f` | Current character `a.charAt(e)` |

### Step-by-Step Walkthrough
1. Allocate `b = new int[128]` (all initialized to `0`, meaning "not yet seen").
2. For each index `e`, read character `f = a.charAt(e)`.
3. Advance `c = Math.max(c, b[f])`. Using `Math.max` prevents `c` from moving **backward** if `f` appeared before the current window (e.g., `"abba"` when reaching the second `'a'`).
4. Update the best window length `d = Math.max(d, e - c + 1)`.
5. Record `b[f] = e + 1` so any future duplicate jumps immediately after index `e`.
6. Return `d`.

### Edge Cases
- **Empty string `""`**: loop does not run, returns `0`.
- **Stale duplicate outside window** (`"abba"`): at index `3` (`'a'`), `b['a'] = 1` while `c = 2`, so `Math.max(2, 1)` keeps `c = 2`.
- **Assumption:** characters are within ASCII (`0..127`), which matches LeetCode's problem constraints.

### Complexity Analysis
- **Time Complexity:** $O(n)$ — single pass over the string with $O(1)$ array lookup.
- **Space Complexity:** $O(1)$ — fixed `int[128]` table regardless of input length.
