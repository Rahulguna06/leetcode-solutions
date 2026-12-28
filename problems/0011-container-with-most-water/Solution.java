class Solution {
    public int maxArea(int[] a) {
        int b = 0;
        int c = a.length - 1;
        int d = 0;
        while (b < c) {
            int e = Math.min(a[b], a[c]);
            d = Math.max(d, e * (c - b));
            if (a[b] < a[c]) {
                b++;
            } else {
                c--;
            }
        }
        return d;
    }
}
