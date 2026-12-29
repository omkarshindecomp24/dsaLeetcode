class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        int j = nums2.length - 1;
        while (j > -1) {

            while (!st.isEmpty() && st.peek() < nums2[j]) {
                st.pop();
            }
            if (st.isEmpty()) {
                hm.put(nums2[j], -1);
            } else {
                hm.put(nums2[j], st.peek());
            }
            st.push(nums2[j]);
            j--;
        }
        int[] ans = new int[nums1.length];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = hm.get(nums1[i]);
        }
        return ans;
    }
}