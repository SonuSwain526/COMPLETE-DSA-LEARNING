class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[nums2.length];
        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= nums2[i]) st.pop();
            if (st.isEmpty()) nge[i] = -1;
            else nge[i] = st.peek();
            st.push(nums2[i]);
        }
        int[] ans = new int[nums1.length];
        for (int j = 0; j < nums1.length; j++){
            for (int i = 0; i < nums2.length; i++) {
                if (nums2[i] == nums1[j]) ans[j] = nge[i];
            }
        }
        return ans;
    }
}