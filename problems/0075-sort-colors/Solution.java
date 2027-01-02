class Solution {
    public void sortColors(int[] a) {
        int b = 0;
        int c = 0;
        int d = a.length - 1;
        while (c <= d) {
            if (a[c] == 0) {
                int e = a[b];
                a[b] = a[c];
                a[c] = e;
                b++;
                c++;
            } else if (a[c] == 1) {
                c++;
            } else {
                int e = a[c];
                a[c] = a[d];
                a[d] = e;
                d--;
            }
        }
    }
}
