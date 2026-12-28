class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }
        for (int i = 1; i < n; i++) diff[i] += diff[i-1];
        int l = 0, r = 0;

        int ans = 0;

        while (l < n && r < n) {
            if (diff[r] == 0) {
                while (diff[r] == 0 && r < n) r++;
                int size = r - l;
                ans +=(int) Math.ceil((size)/ 3.0);
                l = r;
            }
            // if (diff[r] > 0) {
            //     int size = r - l;
            //     ans +=(int) Math.ceil((size)/ 3.0);
            //     l = r;
            // }
            r++;
            l = r;
        }
        // ans += (int) Math.ceil((r - l) / 3.0);
        // System.out.println(l + " " + r);
        // System.out.println(Arrays.toString(diff));
        return ans;
    }
}