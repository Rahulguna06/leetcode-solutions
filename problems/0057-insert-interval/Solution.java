class Solution {
    public int[][] insert(int[][] a, int[] b) {
        List<int[]> r = new ArrayList<>();
        int i = 0;
        int n = a.length;
        while (i < n && a[i][1] < b[0]) {
            r.add(a[i]);
            i++;
        }
        int s = b[0];
        int e = b[1];
        while (i < n && a[i][0] <= e) {
            s = Math.min(s, a[i][0]);
            e = Math.max(e, a[i][1]);
            i++;
        }
        r.add(new int[]{s, e});
        while (i < n) {
            r.add(a[i]);
            i++;
        }
        return r.toArray(new int[r.size()][]);
    }
}
