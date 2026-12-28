# 28. Find the Index of the First Occurrence in a String

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Built-in `String.indexOf`
- **Problem Link:** https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
- **Submission:** [#2223005374](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/submissions/2223005374/) — Accepted (`88 / 88 testcases passed`)
- **Solved At:** Dec 23, 2026 09:56 IST (`2026-12-23T04:26:56Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.44 MB (Beats 66.34%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int strStr(String a, String b) {
        return a.indexOf(b);
    }
}
```

## Explanation

### Approach: Built-in `String.indexOf`
Delegate substring search directly to Java's standard library `String.indexOf(String)`, which finds the smallest starting index where `b` appears inside `a`, or returns `-1` if absent.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input haystack string |
| `b` | Target needle substring to locate within `a` |

### Step-by-Step Walkthrough
1. Invoke `a.indexOf(b)`.
2. Return the zero-based starting index of the first occurrence of `b` in `a`, or `-1` if `b` does not occur in `a`.

### Edge Cases
- **Needle absent (e.g., `"leetcode"`, `"leeto"`):** `indexOf` returns `-1`.
- **Needle equals haystack or occurs at start:** returns `0`.
- **Needle longer than haystack:** `indexOf` immediately returns `-1`.
- **Empty needle (`""`):** `String.indexOf("")` returns `0`.

### Complexity Analysis
- **Time Complexity:** $O(n \cdot m)$ worst case (depends on the JDK's `String.indexOf` implementation, which is typically optimized/intrinsified on modern JVMs).
- **Space Complexity:** $O(1)$ — no auxiliary data structures allocated.
