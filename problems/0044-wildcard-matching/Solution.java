class Solution {
    public boolean isMatch(String a, String b) {
        int c = 0;
        int d = 0;
        int e = -1;
        int f = 0;
        while (c < a.length()) {
            if (d < b.length() && (b.charAt(d) == '?' || b.charAt(d) == a.charAt(c))) {
                c++;
                d++;
            } else if (d < b.length() && b.charAt(d) == '*') {
                e = d;
                f = c;
                d++;
            } else if (e != -1) {
                d = e + 1;
                f++;
                c = f;
            } else {
                return false;
            }
        }
        while (d < b.length() && b.charAt(d) == '*') {
            d++;
        }
        return d == b.length();
    }
}
