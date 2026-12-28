class Solution {
    public int divide(int a, int b) {
        if (a == Integer.MIN_VALUE && b == -1) {
            return Integer.MAX_VALUE;
        }
        boolean c = (a < 0) ^ (b < 0);
        long d = Math.abs((long) a);
        long e = Math.abs((long) b);
        long f = 0;
        for (int g = 31; g >= 0; g--) {
            if ((d >> g) >= e) {
                d -= (e << g);
                f += (1L << g);
            }
        }
        return c ? (int) -f : (int) f;
    }
}
