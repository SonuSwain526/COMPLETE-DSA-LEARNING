class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        // for(int i = 0; i < x.length; i++) x[i] = -1;

        for (int i = 0; i < n; i++) {
            if (map.getOrDefault(nums[i], -1) != -1) {
                if (Math.abs(map.get(nums[i]) - i) <= k) return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }
}