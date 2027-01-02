class Solution {
    public List<String> fullJustify(String[] a, int m) {
        List<String> r = new ArrayList<>();
        int i = 0;
        while (i < a.length) {
            int l = a[i].length();
            int j = i + 1;
            while (j < a.length && l + 1 + a[j].length() <= m) {
                l += 1 + a[j].length();
                j++;
            }
            int w = j - i;
            int g = w - 1;
            StringBuilder b = new StringBuilder();
            if (j == a.length || w == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        b.append(' ');
                    }
                    b.append(a[k]);
                }
                while (b.length() < m) {
                    b.append(' ');
                }
            } else {
                int s = m - (l - g);
                int p = s / g;
                int q = s % g;
                for (int k = i; k < j; k++) {
                    b.append(a[k]);
                    if (k < j - 1) {
                        int u = p + (k - i < q ? 1 : 0);
                        for (int v = 0; v < u; v++) {
                            b.append(' ');
                        }
                    }
                }
            }
            r.add(b.toString());
            i = j;
        }
        return r;
    }
}
