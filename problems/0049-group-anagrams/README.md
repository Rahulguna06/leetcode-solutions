# 49. Group Anagrams

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Sorted char array canonical key in `HashMap`
- **Problem Link:** https://leetcode.com/problems/group-anagrams/
- **Submission:** [#2223014171](https://leetcode.com/problems/group-anagrams/submissions/2223014171/) — Accepted (`130 / 130 testcases passed`)
- **Solved At:** Dec 23, 2026 10:11 IST (`2026-12-23T04:41:52Z`)
- **Runtime:** 7 ms (Beats 85.96%)
- **Memory:** 49.80 MB (Beats 16.61%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public List<List<String>> groupAnagrams(String[] a) {
        Map<String, List<String>> b = new HashMap<>();
        for (String c : a) {
            char[] d = c.toCharArray();
            Arrays.sort(d);
            String e = new String(d);
            b.computeIfAbsent(e, f -> new ArrayList<>()).add(c);
        }
        return new ArrayList<>(b.values());
    }
}
```

## Explanation

### Approach: Sorted Char Array Canonical Key in `HashMap`
Two strings are anagrams if and only if sorting their characters yields the exact same canonical string. For each word `c`, sort its char array `d` into key `e`, append `c` to the corresponding bucket in `HashMap` `b` via `computeIfAbsent`, and finally return all bucket lists.

### Variable Mapping
| Variable | Meaning |
|----------|---------|
| `a` | Input array of strings (`strs`) |
| `b` | `HashMap<String, List<String>>` mapping canonical sorted keys to anagram groups |
| `c` | Current string element from `a` |
| `d` | Character array copy of `c`, sorted ascending |
| `e` | Canonical sorted key `new String(d)` |
| `f` | Lambda parameter inside `computeIfAbsent` creating a new bucket list |

### Step-by-Step Walkthrough
1. Initialize empty map `b = new HashMap<>()`.
2. For each string `c` in `a`:
   - Convert `c` to `char[] d`, sort `d` ascending via `Arrays.sort(d)`, and build key `e = new String(d)`.
   - Insert `c` into `b.computeIfAbsent(e, f -> new ArrayList<>())`.
3. Return `new ArrayList<>(b.values())`.

### Edge Cases
- **Empty strings (`["", ""]`):** sort to key `""` and group together as `[["", ""]]`.
- **Single string (`["a"]`):** returns `[["a"]]`.
- **No shared anagrams:** each string creates its own singleton bucket.

### Complexity Analysis
- **Time Complexity:** $O(n \cdot k \log k)$ — for $n$ strings of maximum length $k$, sorting each char array takes $O(k \log k)$.
- **Space Complexity:** $O(n \cdot k)$ — stores all input strings and their sorted keys in map `b`.
