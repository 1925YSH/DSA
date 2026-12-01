
class Solution {

    private static final long LIMIT = 2_000_000_001L;

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long total = count(mid, a, b, c);

            if (total >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long count(long mid, long a, long b, long c) {

        long lcmAB = lcmCapped(a, b);
        long lcmAC = lcmCapped(a, c);
        long lcmBC = lcmCapped(b, c);

        long lcmABC = lcmCapped(lcmAB, c);

        long total = mid / a
                   + mid / b
                   + mid / c;

        total -= mid / lcmAB;
        total -= mid / lcmAC;
        total -= mid / lcmBC;

        total += mid / lcmABC;

        return total;
    }

    private long lcmCapped(long x, long y) {

        long gcd = gcd(x, y);

        long value = x / gcd;

        if (value > LIMIT / y) {
            return LIMIT;
        }

        return value * y;
    }

    private long gcd(long x, long y) {

        while (y != 0) {

            long remainder = x % y;

            x = y;
            y = remainder;
        }

        return x;
    }
}
