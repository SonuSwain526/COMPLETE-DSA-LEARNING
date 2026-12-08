class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        // long[] x = new long[n];
        long sum = 0;
        for (int cur: nums) sum += (long)cur;
        long cur = 0;

        int min = -1;
        long inn = 0;
        long curmin = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            cur += (long)nums[i];
            if (i == n - 1) inn = Math.round(cur / (long)(i + 1));
            else inn = Math.abs( (Math.round(cur / (long)(i + 1))) - (Math.round((sum - cur) / (long) (n - i - 1))) );
            // System.out.println(inn);
            if (inn < curmin) {
                curmin = inn;
                min = i;
            }

        }
        return min;
    }
}