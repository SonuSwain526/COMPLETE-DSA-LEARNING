class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int cur: nums) pq.add((long)Math.abs(cur));

        long f = pq.poll();
        long s = pq.poll();
        return (long)Math.pow(10, 5) * f * s;

    }
}