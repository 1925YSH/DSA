class Solution {
    public int flipLights(int n, int presses) {

        HashSet<String> set = new HashSet<>();

        n = Math.min(n, 3);

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count <= presses && (presses - count) % 2 == 0) {

                StringBuilder sb = new StringBuilder();

                for (int i = 1; i <= n; i++) {

                    int bulb = 1;

                    // Button 1: Flip all bulbs
                    if ((mask & 1) != 0) {
                        bulb ^= 1;
                    }

                    // Button 2: Flip even positions
                    if ((mask & 2) != 0 && i % 2 == 0) {
                        bulb ^= 1;
                    }

                    // Button 3: Flip odd positions
                    if ((mask & 4) != 0 && i % 2 == 1) {
                        bulb ^= 1;
                    }

                    // Button 4: Flip positions 3k + 1
                    if ((mask & 8) != 0 && i % 3 == 1) {
                        bulb ^= 1;
                    }

                    sb.append(bulb);
                }

                set.add(sb.toString());
            }
        }

        return set.size();
    }
}