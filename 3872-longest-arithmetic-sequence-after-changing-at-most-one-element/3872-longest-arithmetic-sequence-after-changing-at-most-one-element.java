
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int m = n - 1;

        // Step 1: Calculate differences between adjacent elements
        int[] diff = new int[m];

        for (int i = 0; i < m; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        // Step 2: Consecutive equal differences ending at each index
        int[] left = new int[m];
        left[0] = 1;

        int maxRun = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }

            maxRun = Math.max(maxRun, left[i]);
        }

        // Step 3: Consecutive equal differences starting at each index
        int[] right = new int[m];
        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 4: We can extend an existing arithmetic subarray
        // by replacing one adjacent element
        int ans = Math.min(n, maxRun + 2);

        // Step 5: Try replacing each interior element
        for (int i = 1; i < n - 1; i++) {

            int gap = nums[i + 1] - nums[i - 1];

            // Both neighbors must have the same difference
            if (gap % 2 != 0) {
                continue;
            }

            int d = gap / 2;

            int l = 0;
            int r = 0;

            // Equal-difference run on the left
            if (i - 2 >= 0 && diff[i - 2] == d) {
                l = left[i - 2];
            }

            // Equal-difference run on the right
            if (i + 1 < m && diff[i + 1] == d) {
                r = right[i + 1];
            }

            // Left elements + replaced element + right elements
            int length = l + r + 3;

            ans = Math.max(ans, length);
        }

        return ans;
    }
}
