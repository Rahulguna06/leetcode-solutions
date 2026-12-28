class Solution {
    public String longestCommonPrefix(String[] a) {
        if (a == null || a.length == 0) {
            return "";
        }
        String b = a[0];
        for (int c = 1; c < a.length; c++) {
            while (!a[c].startsWith(b)) {
                b = b.substring(0, b.length() - 1);
                if (b.isEmpty()) {
                    return "";
                }
            }
        }
        return b;
    }
}
