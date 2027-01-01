class Solution {
    public int trap(int[] a) {
        int b = 0;
        int c = a.length - 1;
        int d = 0;
        int e = 0;
        int f = 0;
        while (b < c) {
            if (a[b] < a[c]) {
                if (a[b] >= d) {
                    d = a[b];
                } else {
                    f += d - a[b];
                }
                b++;
            } else {
                if (a[c] >= e) {
                    e = a[c];
                } else {
                    f += e - a[c];
                }
                c--;
            }
        }
        return f;
    }
}
