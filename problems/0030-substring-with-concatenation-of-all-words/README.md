# 30. Substring with Concatenation of All Words

- **Difficulty:** Hard
- **Language:** Java
- **Approach:** Offset-grouped word-aligned sliding window with frequency `HashMap`
- **Problem Link:** https://leetcode.com/problems/substring-with-concatenation-of-all-words/
- **Submission:** [#2223005966](https://leetcode.com/problems/substring-with-concatenation-of-all-words/submissions/2223005966/) — Accepted (`183 / 183 testcases passed`)
- **Solved At:** Dec 23, 2026 09:57 IST (`2026-12-23T04:27:54Z`)
- **Runtime:** 12 ms (Beats 88.05%)
- **Memory:** 46.91 MB (Beats 25.63%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<Integer> findSubstring(String a, String[] b) {
        List<Integer> c = new java.util.ArrayList<>();
        if (a == null || b == null || b.length == 0) {
            return c;
        }
        int d = b[0].length();
        int e = b.length;
        int f = a.length();
        if (f < d * e) {
            return c;
        }
        java.util.Map<String, Integer> g = new java.util.HashMap<>();
        for (String h : b) {
            g.put(h, g.getOrDefault(h, 0) + 1);
        }
        for (int i = 0; i < d; i++) {
            java.util.Map<String, Integer> j = new java.util.HashMap<>();
            int k = i;
            int l = 0;
            for (int m = i; m + d <= f; m += d) {
                String n = a.substring(m, m + d);
                if (g.containsKey(n)) {
                    j.put(n, j.getOrDefault(n, 0) + 1);
                    l++;
                    while (j.get(n) > g.get(n)) {
                        String o = a.substring(k, k + d);
                        j.put(o, j.get(o) - 1);
                        l--;
                        k += d;
                    }
                    if (l == e) {
                        c.add(k);
                        String p = a.substring(k, k + d);
                        j.put(p, j.get(p) - 1);
                        l--;
                        k += d;
                    }
                } else {
                    j.clear();
                    l = 0;
                    k = m + d;
                }
            }
        }
        return c;
    }
}
```

## Explanation

### Approach: Offset-Grouped Word-Aligned Sliding Window with Frequency `HashMap`
Since every word in `b` shares the same length `d`, any valid concatenated substring must align to one of the `d` modulo offsets `i = 0..d-1`. Run a word-stepped sliding window independently for each offset: expand by one word `n`, shrink from the left whenever `n` exceeds its allowed count in target map `g`, record `k` when `l == e`, and reset the window immediately on any word not in `g`.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input string `s` |
| `b` | Array of equal-length target words (`words`) |
| `c` | Result list storing all valid starting indices |
| `d` | Length of each word (`b[0].length()`) |
| `e` | Total number of words (`b.length`) |
| `f` | Length of input string `a` |
| `g` | Target frequency map of words in `b` |
| `h` | Each word iterated while populating `g` |
| `i` | Starting alignment offset (`0` to `d - 1`) |
| `j` | Current sliding-window word frequency map |
| `k` | Left boundary character index of the current window |
| `l` | Count of matched words currently inside the window |
| `m` | Right-edge word start index advancing in steps of `d` |
| `n` | Current candidate word `a.substring(m, m + d)` |
| `o` | Word popped from the left while shrinking an over-counted word |
| `p` | Word popped from the left after recording a complete match |

### Step-by-Step Walkthrough
1. Guard against `null` inputs, empty `b`, or `f < d * e`, returning empty list `c`.
2. Build target frequency map `g` counting occurrences of every word `h` in `b`.
3. For each alignment offset `i` from `0` to `d - 1`:
   - Reset window map `j`, left boundary `k = i`, and matched-word count `l = 0`.
   - Step `m` from `i` while `m + d <= f` by `d`, extracting word `n = a.substring(m, m + d)`:
     - If `g.containsKey(n)`: increment `j[n]` and `l`. While `j.get(n) > g.get(n)`, decrement left word `o = a.substring(k, k + d)`, decrement `l`, and shift `k += d`.
     - If `l == e`, record starting index `k` in `c`, then slide past left word `p = a.substring(k, k + d)` (decrement `j[p]`, `l--`, `k += d`) to continue searching overlapping matches.
     - Otherwise (`n` is not in `g`), clear `j`, reset `l = 0`, and jump `k = m + d`.
4. Return `c`.

### Edge Cases
- **String shorter than total concatenated length (`f < d * e`):** returns empty list immediately.
- **Duplicate words in `b`:** handled accurately via frequency counts in `g` and the `while (j.get(n) > g.get(n))` shrink loop.
- **Overlapping valid windows (e.g., `"barfoofoobarthefoobarman"`):** sliding the left edge by one word after `l == e` captures every overlapping start index.
- **Invalid word mid-string:** clearing `j` and jumping `k = m + d` discards impossible prefixes in one step.

### Complexity Analysis
- **Time Complexity:** $O(n \cdot w)$ (amortized $O(n)$ word-slice operations across $w$ alignment offsets, where $n = |a|$ and $w = d$ is word length, with each substring slice costing $O(w)$).
- **Space Complexity:** $O(m \cdot w)$ — for the target map `g` and window map `j` storing up to $m = e$ words of length $w$.
