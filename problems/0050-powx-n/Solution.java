class Solution {
    public double myPow(double a, int b) {
        long c = b;
        if (c < 0) {
            c = -c;
        }
        double d = 1.0;
        while (c > 0) {
            if ((c & 1L) == 1L) {
                d *= a;
            }
            a *= a;
            c >>= 1;
        }
        return b < 0 ? 1.0 / d : d;
    }
}
