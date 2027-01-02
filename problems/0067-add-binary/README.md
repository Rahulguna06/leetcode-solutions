# 67. Add Binary

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Reverse two-pointer binary addition with bit masking/shifting into a `StringBuilder`
- **Problem Link:** https://leetcode.com/problems/add-binary/
- **Submission:** [#2226690702](https://leetcode.com/problems/add-binary/submissions/2226690702/) — Accepted (`296 / 296 testcases passed`)
- **Solved At:** Dec 28, 2026 19:39
- **Runtime:** 2 ms (Beats 88.50%)
- **Memory:** 42.96 MB (Beats 63.36%)

## Verbatim Submitted Solution (`Solution.java`)

```java
class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int c = 0;
        StringBuilder r = new StringBuilder();
        while (i >= 0 || j >= 0 || c > 0) {
            int s = c;
            if (i >= 0) {
                s += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                s += b.charAt(j--) - '0';
            }
            r.append((char) ('0' + (s & 1)));
            c = s >> 1;
        }
        return r.reverse().toString();
    }
}
```

## Explanation

### Approach: Two-Pointer Binary Carry Addition

Start pointers `i` and `j` at the ends of strings `a` and `b` with carry `c = 0`. While either string has remaining bits or `c > 0`, sum the available bits and `c` into `s`, append the least-significant bit `(s & 1)` as a char, and update `c = s >> 1`. Finally reverse `r` to obtain the result.

### Variable Mapping

| Variable | Meaning |
| --- | --- |
| `a` | First binary string |
| `b` | Second binary string |
| `i` | Backward index in `a` |
| `j` | Backward index in `b` |
| `c` | Current carry bit (`0` or `1`) |
| `r` | `StringBuilder` collecting result bits in reverse |
| `s` | Bit sum for the current column (`0..3`) |

### Step-by-Step Walkthrough

For `a = "11", b = "1"`:

- Step 1: `s = 0 + 1 + 1 = 2` -> append `'0'`, `c = 1`.
- Step 2: `s = 1 + 1 = 2` -> append `'0'`, `c = 1`.
- Step 3: `s = 1` -> append `'1'`, `c = 0`.
- Reversing `"001"` returns `"100"`.

### Edge Cases

- `"0" + "0"`: runs one iteration, appends `'0'`, returns `"0"`.
- Unequal string lengths: handled seamlessly by independent `i >= 0` and `j >= 0` checks.

### Complexity Analysis

- **Time Complexity:** $O(\max(m, n))$ — processes each bit position once plus the linear reverse.
- **Space Complexity:** $O(\max(m, n))$ — stores the output string in `r`.
