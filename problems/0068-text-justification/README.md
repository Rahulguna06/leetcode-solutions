# 68. Text Justification

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Greedy line packing followed by even space distribution (left-justified for last or single-word lines)
- **Problem Link:** https://leetcode.com/problems/text-justification/
- **Submission:** [#2226691277](https://leetcode.com/problems/text-justification/submissions/2226691277/) — Accepted (`30 / 30 testcases passed`)
- **Solved At:** Dec 28, 2026 19:40
- **Runtime:** 0 ms (Beats 100.00%)
- **Memory:** 43.26 MB (Beats 7.43%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<String> fullJustify(String[] a, int m) {
        List<String> r = new ArrayList<>();
        int i = 0;
        while (i < a.length) {
            int l = a[i].length();
            int j = i + 1;
            while (j < a.length && l + 1 + a[j].length() <= m) {
                l += 1 + a[j].length();
                j++;
            }
            int w = j - i;
            int g = w - 1;
            StringBuilder b = new StringBuilder();
            if (j == a.length || w == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        b.append(' ');
                    }
                    b.append(a[k]);
                }
                while (b.length() < m) {
                    b.append(' ');
                }
            } else {
                int s = m - (l - g);
                int p = s / g;
                int q = s % g;
                for (int k = i; k < j; k++) {
                    b.append(a[k]);
                    if (k < j - 1) {
                        int u = p + (k - i < q ? 1 : 0);
                        for (int v = 0; v < u; v++) {
                            b.append(' ');
                        }
                    }
                }
            }
            r.add(b.toString());
            i = j;
        }
        return r;
    }
}
```

## Explanation

### Approach: Greedy Line Packing + Space Distribution

For each line starting at index `i`, greedily extend `j` while adding a space plus `a[j]` stays within `m`. If the line is the last line (`j == a.length`) or contains only one word (`w == 1`), join words with single spaces and pad trailing spaces on the right to length `m`. Otherwise compute total spaces `s = m - (l - g)` across `g = w - 1` gaps, giving each gap `p = s / g` spaces plus `1` extra space to the leftmost `q = s % g` gaps.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | Input array of words |
| `m` | Maximum line width (`maxWidth`) |
| `r` | Output list of justified lines |
| `i` | Starting word index of current line |
| `l` | Minimum packed length of current line (words + single spaces) |
| `j` | Exclusive ending word index of current line |
| `w` | Number of words on current line (`j - i`) |
| `g` | Number of gaps between words (`w - 1`) |
| `b` | `StringBuilder` building the current line |
| `k` | Word index within `[i, j)` |
| `s` | Total spaces to distribute on a fully justified line |
| `p` | Base spaces per gap (`s / g`) |
| `q` | Remainder spaces assigned to the first `q` gaps (`s % g`) |
| `u` | Spaces written after word `k` |
| `v` | Loop counter for appending spaces |

### Step-by-Step Walkthrough

For `a = ["This", "is", "an", "example", "of", "text", "justification."], m = 16`:

- Line 1: `["This", "is", "an"]` (`w = 3, g = 2, l = 10`). `s = 16 - 8 = 8`, `p = 4, q = 0` -> `"This    is    an"`.
- Line 2: `["example", "of", "text"]` (`w = 3, g = 2, l = 15`). `s = 16 - 13 = 3`, `p = 1, q = 1` -> `"example  of text"`.
- Line 3 (last): `["justification."]` -> left-justified + padded -> `"justification.  "`.

### Edge Cases

- Single word matching `m`: `w == 1`, zero padding spaces appended.
- Last line with multiple words: single spaces between words, remaining spaces padded at the end.

### Complexity Analysis

- **Time Complexity:** $O(T)$ — where `T` is the total number of characters across all output lines (each word and space appended once).
- **Space Complexity:** $O(m)$ auxiliary per line (excluding the output list `r`).
