class Solution {
    public List<List<Integer>> combinationSum2(int[] a, int b) {
        java.util.Arrays.sort(a);
        List<List<Integer>> c = new java.util.ArrayList<>();
        go(a, b, 0, new java.util.ArrayList<>(), c);
        return c;
    }

    private void go(int[] a, int b, int c, List<Integer> d, List<List<Integer>> e) {
        if (b == 0) {
            e.add(new java.util.ArrayList<>(d));
            return;
        }
        for (int f = c; f < a.length; f++) {
            if (f > c && a[f] == a[f - 1]) {
                continue;
            }
            if (a[f] > b) {
                break;
            }
            d.add(a[f]);
            go(a, b - a[f], f + 1, d, e);
            d.remove(d.size() - 1);
        }
    }
}
