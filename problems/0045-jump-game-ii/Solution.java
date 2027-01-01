class Solution {
    public int jump(int[] a) {
        int b = 0;
        int c = 0;
        int d = 0;
        for (int e = 0; e < a.length - 1; e++) {
            d = Math.max(d, e + a[e]);
            if (e == c) {
                b++;
                c = d;
            }
        }
        return b;
    }
}
