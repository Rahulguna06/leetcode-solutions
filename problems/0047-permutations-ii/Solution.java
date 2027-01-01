class Solution {
    public List<List<Integer>> permuteUnique(int[] a) {
        Arrays.sort(a);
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
            if (c[e]) {
                continue;
            }
            if (e > 0 && a[e] == a[e - 1] && !c[e - 1]) {
                continue;
            }
            c[e] = true;
            d.add(a[e]);
            dfs(a, c, d, b);
            d.remove(d.size() - 1);
            c[e] = false;
        }
    }
}
