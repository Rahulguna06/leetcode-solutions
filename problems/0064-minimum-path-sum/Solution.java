class Solution {
    public int minPathSum(int[][] a) {
        int m = a.length;
        int n = a[0].length;
        int[] d = new int[n];
        d[0] = a[0][0];
        for (int j = 1; j < n; j++) {
            d[j] = d[j - 1] + a[0][j];
        }
        for (int i = 1; i < m; i++) {
            d[0] += a[i][0];
            for (int j = 1; j < n; j++) {
                d[j] = Math.min(d[j], d[j - 1]) + a[i][j];
            }
        }
        return d[n - 1];
    }
}
