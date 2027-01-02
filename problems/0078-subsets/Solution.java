class Solution {
    public List<List<Integer>> subsets(int[] a) {
        List<List<Integer>> b = new ArrayList<>();
        b.add(new ArrayList<>());
        for (int c : a) {
            int d = b.size();
            for (int e = 0; e < d; e++) {
                List<Integer> f = new ArrayList<>(b.get(e));
                f.add(c);
                b.add(f);
            }
        }
        return b;
    }
}
