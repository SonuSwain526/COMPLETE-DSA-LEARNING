class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] f = new int[100];
        for (int cur: bulbs) f[cur-1]++;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < 100; i++){
            if (f[i] != 0 && f[i] % 2 != 0) ans.add(i+1);
        }
        return ans;
    }
}