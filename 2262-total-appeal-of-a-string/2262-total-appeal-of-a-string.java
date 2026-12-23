class Solution {
    public long appealSum(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        char[] arr = s.toCharArray();
        int n = arr.length;
        int[] pc = new int[n];
        // int[] fc = new int[n];
        for (int i = 0; i < n; i++) {
            if (map.containsKey(arr[i])) {
                pc[i] = map.get(arr[i]);
            }else pc[i] = -1;
            map.put(arr[i], i);
        }
        // map = new HashMap<>();
        // for (int i = n - 1; i >= 0; i--) {
        //     if (map.containsKey(arr[i])) {
        //         fc[i] = map.get(arr[i]);
        //     }else fc[i] = n;    
        //     map.put(arr[i], i);
        // }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            long pl = i - pc[i];
            long fl = n - i;
            ans += pl * fl;
        }
        // System.out.println(Arrays.toString(pc));
        // System.out.println(Arrays.toString(fc));
        return ans;
    }
}