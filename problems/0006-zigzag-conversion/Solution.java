class Solution {
    public String convert(String a, int b) {
        if (b == 1 || a.length() <= b) {
            return a;
        }
        StringBuilder[] c = new StringBuilder[b];
        for (int d = 0; d < b; d++) {
            c[d] = new StringBuilder();
        }
        int e = 0;
        int f = 1;
        for (int g = 0; g < a.length(); g++) {
            c[e].append(a.charAt(g));
            if (e == 0) {
                f = 1;
            } else if (e == b - 1) {
                f = -1;
            }
            e += f;
        }
        StringBuilder h = new StringBuilder();
        for (StringBuilder i : c) {
            h.append(i);
        }
        return h.toString();
    }
}
