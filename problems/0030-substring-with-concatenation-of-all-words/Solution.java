class Solution {
    public List<Integer> findSubstring(String a, String[] b) {
        List<Integer> c = new java.util.ArrayList<>();
        if (a == null || b == null || b.length == 0) {
            return c;
        }
        int d = b[0].length();
        int e = b.length;
        int f = a.length();
        if (f < d * e) {
            return c;
        }
        java.util.Map<String, Integer> g = new java.util.HashMap<>();
        for (String h : b) {
            g.put(h, g.getOrDefault(h, 0) + 1);
        }
        for (int i = 0; i < d; i++) {
            java.util.Map<String, Integer> j = new java.util.HashMap<>();
            int k = i;
            int l = 0;
            for (int m = i; m + d <= f; m += d) {
                String n = a.substring(m, m + d);
                if (g.containsKey(n)) {
                    j.put(n, j.getOrDefault(n, 0) + 1);
                    l++;
                    while (j.get(n) > g.get(n)) {
                        String o = a.substring(k, k + d);
                        j.put(o, j.get(o) - 1);
                        l--;
                        k += d;
                    }
                    if (l == e) {
                        c.add(k);
                        String p = a.substring(k, k + d);
                        j.put(p, j.get(p) - 1);
                        l--;
                        k += d;
                    }
                } else {
                    j.clear();
                    l = 0;
                    k = m + d;
                }
            }
        }
        return c;
    }
}
