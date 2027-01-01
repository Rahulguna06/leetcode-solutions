class Solution {
    public List<List<Integer>> fourSum(int[] a, int b) {
        java.util.Arrays.sort(a);
        List<List<Integer>> c = new java.util.ArrayList<>();
        int d = a.length;
        for (int e = 0; e < d - 3; e++) {
            if (e > 0 && a[e] == a[e - 1]) {
                continue;
            }
            for (int f = e + 1; f < d - 2; f++) {
                if (f > e + 1 && a[f] == a[f - 1]) {
                    continue;
                }
                int g = f + 1;
                int h = d - 1;
                while (g < h) {
                    long i = (long) a[e] + a[f] + a[g] + a[h];
                    if (i == b) {
                        c.add(java.util.Arrays.asList(a[e], a[f], a[g], a[h]));
                        while (g < h && a[g] == a[g + 1]) {
                            g++;
                        }
                        while (g < h && a[h] == a[h - 1]) {
                            h--;
                        }
                        g++;
                        h--;
                    } else if (i < b) {
                        g++;
                    } else {
                        h--;
                    }
                }
            }
        }
        return c;
    }
}
