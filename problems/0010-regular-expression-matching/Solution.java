class Solution {
    public boolean isMatch(String a, String b) {
        int c = a.length();
        int d = b.length();
        boolean[][] e = new boolean[c + 1][d + 1];
        e[0][0] = true;
        for (int f = 2; f <= d; f++) {
            if (b.charAt(f - 1) == '*') {
                e[0][f] = e[0][f - 2];
            }
        }
        for (int g = 1; g <= c; g++) {
            for (int h = 1; h <= d; h++) {
                char i = b.charAt(h - 1);
                if (i == '*') {
                    e[g][h] = e[g][h - 2];
                    char j = b.charAt(h - 2);
                    if (j == '.' || j == a.charAt(g - 1)) {
                        e[g][h] = e[g][h] || e[g - 1][h];
                    }
                } else if (i == '.' || i == a.charAt(g - 1)) {
                    e[g][h] = e[g - 1][h - 1];
                }
            }
        }
        return e[c][d];
    }
}
