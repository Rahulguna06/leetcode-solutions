class Solution {
    public int[][] merge(int[][] a) {
        Arrays.sort(a, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> r = new ArrayList<>();
        int s = a[0][0];
        int e = a[0][1];
        for (int i = 1; i < a.length; i++) {
            if (a[i][0] <= e) {
                e = Math.max(e, a[i][1]);
            } else {
                r.add(new int[]{s, e});
                s = a[i][0];
                e = a[i][1];
            }
        }
        r.add(new int[]{s, e});
        return r.toArray(new int[r.size()][]);
    }
}
