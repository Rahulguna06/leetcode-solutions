class Solution {
    public int threeSumClosest(int[] a, int b) {
        java.util.Arrays.sort(a);
        int c = a[0] + a[1] + a[2];
        for (int d = 0; d < a.length - 2; d++) {
            int e = d + 1;
            int f = a.length - 1;
            while (e < f) {
                int g = a[d] + a[e] + a[f];
                if (Math.abs(g - b) < Math.abs(c - b)) {
                    c = g;
                }
                if (g < b) {
                    e++;
                } else if (g > b) {
                    f--;
                } else {
                    return g;
                }
            }
        }
        return c;
    }
}
