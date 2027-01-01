# 58. Length of Last Word

- **Difficulty:** Easy
- **Language:** Java
- **Approach:** Backward scan skipping trailing spaces and counting last word characters
- **Problem Link:** https://leetcode.com/problems/length-of-last-word/
- **Submission:** [#2226686140](https://leetcode.com/problems/length-of-last-word/submissions/2226686140/) — Accepted (`60 / 60 testcases passed`)
- **Solved At:** Dec 28, 2026 19:33 IST (`2026-12-28T14:03:34Z`)
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 42.37 MB (Beats 79.89%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        int c = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            c++;
            i--;
        }
        return c;
    }
}
```

## Explanation

### Approach: Backward Scan

Starting from the end of the string avoids splitting or allocating substrings. The first loop skips any trailing space characters. The second loop counts non-space characters until the next space or the start of the string is reached.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `s` | Input string |
| `i` | Backward pointer scanning from `s.length() - 1` toward `0` |
| `c` | Character count of the last word |

### Step-by-Step Walkthrough

For `s = "   fly me   to   the moon  "`:

- Init: `i = s.length() - 1` (last space)
- First loop skips the two trailing spaces; stops at `'n'`.
- Second loop counts `'n', 'o', 'o', 'm'` -> `c = 4`, stops at the space before `"moon"`.
- Returns `4`.

### Edge Cases

- Single word with no spaces (e.g., `"Hello"`): first loop does nothing; second loop scans to `i = -1` and returns `5`.
- Single character (e.g., `"a"`): returns `1`.
- Multiple trailing spaces (e.g., `"a   "`): skipped cleanly by the first loop; returns `1`.

### Complexity Analysis

- **Time Complexity:** $O(n)$ — worst case scans the entire string once (often terminates early on the last word).
- **Space Complexity:** $O(1)$ — only two integer counters (`i`, `c`).
