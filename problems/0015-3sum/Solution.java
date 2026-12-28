class Solution {
    public List<List<Integer>> threeSum(int[] a) {
        java.util.Arrays.sort(a);
        List<List<Integer>> b = new java.util.ArrayList<>();
        for (int c = 0; c < a.length - 2; c++) {
            if (a[c] > 0) {
                break;
            }
            if (c > 0 && a[c] == a[c - 1]) {
                continue;
            }
            int d = c + 1;
            int e = a.length - 1;
            while (d < e) {
                int f = a[c] + a[d] + a[e];
                if (f == 0) {
                    b.add(java.util.Arrays.asList(a[c], a[d], a[e]));
                    while (d < e && a[d] == a[d + 1]) {
                        d++;
                    }
                    while (d < e && a[e] == a[e - 1]) {
                        e--;
                    }
                    d++;
                    e--;
                } else if (f < 0) {
                    d++;
                } else {
                    e--;
                }
            }
        }
        return b;
    }
}
