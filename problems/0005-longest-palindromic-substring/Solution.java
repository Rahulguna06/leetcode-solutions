class Solution {
    public String longestPalindrome(String a) {
        if (a == null || a.length() < 1) {
            return "";
        }
        int b = 0;
        int c = 0;
        for (int d = 0; d < a.length(); d++) {
            int e = expand(a, d, d);
            int f = expand(a, d, d + 1);
            int g = Math.max(e, f);
            if (g > c - b + 1) {
                b = d - (g - 1) / 2;
                c = d + g / 2;
            }
        }
        return a.substring(b, c + 1);
    }

    private int expand(String a, int b, int c) {
        while (b >= 0 && c < a.length() && a.charAt(b) == a.charAt(c)) {
            b--;
            c++;
        }
        return c - b - 1;
    }
}
