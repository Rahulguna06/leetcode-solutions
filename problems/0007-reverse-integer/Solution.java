class Solution {
    public int reverse(int a) {
        int b = 0;
        while (a != 0) {
            int c = a % 10;
            a /= 10;
            if (b > Integer.MAX_VALUE / 10 || (b == Integer.MAX_VALUE / 10 && c > 7)) {
                return 0;
            }
            if (b < Integer.MIN_VALUE / 10 || (b == Integer.MIN_VALUE / 10 && c < -8)) {
                return 0;
            }
            b = b * 10 + c;
        }
        return b;
    }
}
