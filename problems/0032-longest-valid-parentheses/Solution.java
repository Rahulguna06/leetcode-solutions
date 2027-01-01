class Solution {
    public int longestValidParentheses(String a) {
        int b = 0;
        int c = 0;
        int d = 0;
        for (int e = 0; e < a.length(); e++) {
            if (a.charAt(e) == '(') {
                b++;
            } else {
                c++;
            }
            if (b == c) {
                d = Math.max(d, 2 * c);
            } else if (c > b) {
                b = 0;
                c = 0;
            }
        }
        b = 0;
        c = 0;
        for (int f = a.length() - 1; f >= 0; f--) {
            if (a.charAt(f) == '(') {
                b++;
            } else {
                c++;
            }
            if (b == c) {
                d = Math.max(d, 2 * b);
            } else if (b > c) {
                b = 0;
                c = 0;
            }
        }
        return d;
    }
}
