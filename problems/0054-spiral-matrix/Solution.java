class Solution {
    public List<Integer> spiralOrder(int[][] a) {
        List<Integer> r = new ArrayList<>();
        int t = 0;
        int b = a.length - 1;
        int l = 0;
        int p = a[0].length - 1;
        while (t <= b && l <= p) {
            for (int j = l; j <= p; j++) {
                r.add(a[t][j]);
            }
            t++;
            for (int i = t; i <= b; i++) {
                r.add(a[i][p]);
            }
            p--;
            if (t <= b) {
                for (int j = p; j >= l; j--) {
                    r.add(a[b][j]);
                }
                b--;
            }
            if (l <= p) {
                for (int i = b; i >= t; i--) {
                    r.add(a[i][l]);
                }
                l++;
            }
        }
        return r;
    }
}
