class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] visible = new boolean[n];

        // Step 1: Mark illumination boundaries
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Find all illuminated positions
        int sum = 0;

        for (int i = 0; i < n; i++) {

            sum += diff[i];

            if (sum > 0) {
                visible[i] = true;
            }
        }

        // Step 3: Install additional bulbs using Greedy
        int count = 0;
        int i = 0;

        while (i < n) {

            if (visible[i]) {
                i++;
            } else {
                count++;
                i += 3;
            }
        }

        return count;
    }
}