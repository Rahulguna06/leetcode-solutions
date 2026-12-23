class Solution {
    public int myAtoi(String a) {
        int b = a.length();
        int c = 0;
        while (c < b && a.charAt(c) == ' ') {
            c++;
        }
        if (c == b) {
            return 0;
        }
        int d = 1;
        if (a.charAt(c) == '+' || a.charAt(c) == '-') {
            d = (a.charAt(c) == '-') ? -1 : 1;
            c++;
        }
        int e = 0;
        int f = Integer.MAX_VALUE / 10;
        while (c < b) {
            char g = a.charAt(c);
            if (g < '0' || g > '9') {
                break;
            }
            int h = g - '0';
            if (e > f || (e == f && h > 7)) {
                return d == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            e = e * 10 + h;
            c++;
        }
        return d * e;
    }
}
