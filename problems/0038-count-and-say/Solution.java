class Solution {
    public String countAndSay(int a) {
        String b = "1";
        for (int c = 1; c < a; c++) {
            StringBuilder d = new StringBuilder();
            int e = 0;
            while (e < b.length()) {
                char f = b.charAt(e);
                int g = 0;
                while (e < b.length() && b.charAt(e) == f) {
                    e++;
                    g++;
                }
                d.append(g).append(f);
            }
            b = d.toString();
        }
        return b;
    }
}
