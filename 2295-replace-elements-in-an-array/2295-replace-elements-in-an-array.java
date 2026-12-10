class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        List<Integer> x = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        // for (int cu)
        for (int i = 0; i < nums.length; i++) {
            // x.add(cur);
            map.put(nums[i], i);
        }

        for (int[] cur: operations) {
            // x.get(cur[0]).set(cur[1]);
            nums[map.get(cur[0])] = cur[1];
            map.put(cur[1], map.get(cur[0]));
        }
        // 
        return nums;
    }
}