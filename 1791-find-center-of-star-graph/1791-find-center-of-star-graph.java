class Solution {
    public int findCenter(int[][] edges) {
        int[] a = new int[edges.length + 2];
        for (int[] cur: edges) {
            a[cur[0]]++;
            a[cur[1]]++;
        }
        for (int i = 1; i < a.length; i++) if (a[i] == edges.length) return i;
        return -1;
    }
}