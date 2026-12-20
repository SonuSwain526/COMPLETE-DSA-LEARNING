class Solution {
    public long subArrayRanges(int[] nums) {
        Stack<Integer> st = new Stack<>();

        int n = nums.length;
        int[] nge = new int[n];
        int[] pge = new int[n];
        int[] nse = new int[n];
        int[] pse = new int[n];

        // Next Greater Element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[i] > nums[st.peek()])
                st.pop();

            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        st = new Stack<>();

        // Previous Greater Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[i] >= nums[st.peek()])
                st.pop();

            pge[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st = new Stack<>();

        // Next Smaller Element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[i] < nums[st.peek()])
                st.pop();

            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        st = new Stack<>();

        // Previous Smaller Element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[i] <= nums[st.peek()])
                st.pop();

            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        long minSum = 0;
        long maxSum = 0;

        for (int i = 0; i < n; i++) {
            long leftSm = i - pse[i];
            long rightSm = nse[i] - i;

            long leftGr = i - pge[i];
            long rightGr = nge[i] - i;

            minSum += leftSm * rightSm * nums[i];
            maxSum += leftGr * rightGr * nums[i];
        }

        return maxSum - minSum;
    }
}