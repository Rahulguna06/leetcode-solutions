class Solution {
    public List<List<Integer>> permute(int[] a) {
        List<List<Integer>> b = new ArrayList<>();
        boolean[] c = new boolean[a.length];
        List<Integer> d = new ArrayList<>();
        dfs(a, c, d, b);
        return b;
    }

    private void dfs(int[] a, boolean[] c, List<Integer> d, List<List<Integer>> b) {
        if (d.size() == a.length) {
            b.add(new ArrayList<>(d));
            return;
        }
        for (int e = 0; e < a.length; e++) {
            if (!c[e]) {
                c[e] = true;
                d.add(a[e]);
                dfs(a, c, d, b);
                d.remove(d.size() - 1);
                c[e] = false;
            }
        }
    }
}
