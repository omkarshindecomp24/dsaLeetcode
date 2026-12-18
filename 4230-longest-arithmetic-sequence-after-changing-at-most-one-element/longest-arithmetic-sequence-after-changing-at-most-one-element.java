class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2)
            return n;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] l = new int[n];
        int[] r = new int[n];
        subarr(nums, left, right, l, r);

        int max = Integer.MIN_VALUE;
        max = Math.max(1 + right[1], left[n - 2] + 1);
        for (int i = 1; i < n - 1; i++) {
            if (i + 1 == n - 1)
                r[i + 1] = l[i - 1];
            if (i - 1 == 0)
                l[i - 1] = r[i + 1];
            if (nums[i + 1] - nums[i - 1] == 2 * l[i - 1] && nums[i + 1] - nums[i - 1] == 2 * r[i + 1]) {
                max = Math.max(left[i - 1] + 1 + right[i + 1], max);
                // max=Math.max(right[i-1]+1+left[i+1],max);
            } else if (nums[i + 1] - nums[i - 1] == 2 * l[i - 1] && nums[i + 1] - nums[i - 1] != 2 * r[i + 1]) {
                max = Math.max(left[i - 1] + 2, max);

            } else if (nums[i + 1] - nums[i - 1] != 2 * l[i - 1] && nums[i + 1] - nums[i - 1] == 2 * r[i + 1]) {

                max = Math.max(right[i + 1] + 2, max);
            }
            max = Math.max(max, Math.max(left[i - 1] + 1, 1 + right[i + 1]));

        }
        max = max = Math.max(max, Math.max(left[0], right[n - 1]));

        return max;
    }

    void subarr(int[] nums, int[] left,
            int[] right,
            int[] l, int[] r) {
        int i = 0, j = 0, n = nums.length, gap = nums[1] - nums[0], size = 1, diff = 0, st = 0;

        for (i = 1; i < n; i++) {
            diff = nums[i] - nums[i - 1];
            r[i - 1] = diff;
            l[i] = diff;
            if (diff == gap) {
                size++;

            } else {
                right[st] = size;
                left[i - 1] = size;
                size = 2;
                st = i - 1;
                gap = diff;

            }
        }
        right[st] = size;
        left[i - 1] = size;
        size = 2;
        st = i - 1;

        gap = diff;
        r[i - 1] = gap;
        // l[i-1]=gap;
        int a = 1, b = 1;
        i = n - 1;
        while (i != -1) {
            if (left[i] == 0) {
                left[i] = a--;
            } else {
                a = left[i] - 1;

            }

            if (right[n - 1 - i] == 0) {
                right[n - 1 - i] = b--;
            } else {
                b = right[n - 1 - i] - 1;
            }
            i--;
        }
        l[0] = 0;
        r[n - 1] = 0;

        // System.out.println(Arrays.toString(left));
        // System.out.println(Arrays.toString(right));
        // System.out.println(Arrays.toString(l));
        // System.out.println(Arrays.toString(r));
    }
}