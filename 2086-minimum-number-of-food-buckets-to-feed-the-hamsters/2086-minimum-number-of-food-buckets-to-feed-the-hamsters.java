
class Solution {
    public int minimumBuckets(String hamsters) {

        int count = 0;
        int n = hamsters.length();

        char[] arr = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Check if left side already has a bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Place bucket on the right if possible
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise, place bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // No empty position available
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
