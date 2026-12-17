
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 2;
            right[i] = 2;
        }

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i < n - 1) {
                long diff = (long) nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    long d = diff / 2;

                    int l = 1;
                    int r = 1;

                    if (i > 1 &&
                        (long) nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i < n - 2 &&
                        (long) nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + r + 1);
                }
            }
        }

        return Math.min(ans, n);
    }
}
