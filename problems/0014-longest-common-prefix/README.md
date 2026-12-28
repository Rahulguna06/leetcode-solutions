# 14. Longest Common Prefix

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Horizontal scanning shrinking prefix until `startsWith` matches
- **Problem Link:** https://leetcode.com/problems/longest-common-prefix/
- **Submission:** [#2222998517](https://leetcode.com/problems/longest-common-prefix/submissions/2222998517/) — Accepted (`126 / 126 testcases passed`)
- **Solved At:** Dec 23, 2026 09:45 IST (`2026-12-23T04:15:45Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.63 MB (Beats 62.17%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String longestCommonPrefix(String[] a) {
        if (a == null || a.length == 0) {
            return "";
        }
        String b = a[0];
        for (int c = 1; c < a.length; c++) {
            while (!a[c].startsWith(b)) {
                b = b.substring(0, b.length() - 1);
                if (b.isEmpty()) {
                    return "";
                }
            }
        }
        return b;
    }
}
```

## Explanation

### Approach: Horizontal Scanning Shrinking Prefix Until `startsWith` Matches
Initialize the candidate prefix `b` to the first string `a[0]`. For each subsequent string `a[c]`, repeatedly trim the last character from `b` until `a[c].startsWith(b)` holds or `b` becomes empty (early exit).

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array of strings (`strs`) |
| `b` | Current candidate common prefix (initialized to `a[0]`) |
| `c` | Loop index traversing strings `1` through `a.length - 1` |

### Step-by-Step Walkthrough
1. Guard against `null` or empty input array `a`, returning `""`.
2. Set `b = a[0]`.
3. For `c` from `1` to `a.length - 1`:
   - While `!a[c].startsWith(b)`, shorten `b = b.substring(0, b.length() - 1)`.
   - If `b.isEmpty()`, return `""` immediately.
4. Return `b`.

### Edge Cases
- **Empty or `null` array:** returns `""`.
- **No common prefix (e.g., `["dog", "racecar", "car"]`):** trims `b` down to empty and exits early.
- **Single string array:** loop skips and returns `a[0]`.

### Complexity Analysis
- **Time Complexity:** $O(S)$ — where $S$ is the sum of all characters across all strings (each prefix reduction strictly decreases `b.length()`).
- **Space Complexity:** $O(1)$ auxiliary (beyond the prefix slice returned).
