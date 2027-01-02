class Solution {
    public List<List<Integer>> combine(int a, int b) {
        List<List<Integer>> c = new ArrayList<>();
        d(1, a, b, new ArrayList<>(), c);
        return c;
    }

    private void d(int e, int f, int g, List<Integer> h, List<List<Integer>> i) {
        if (g == 0) {
            i.add(new ArrayList<>(h));
            return;
        }
        int j = f - g + 1;
        for (int k = e; k <= j; k++) {
            h.add(k);
            d(k + 1, f, g - 1, h, i);
            h.remove(h.size() - 1);
        }
    }
}
