class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(ab, lc);

        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = countUgly(mid, la, lb, lc, ab, ac, bc, abc);

            if (count < n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return (int) left;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long ac, long bc, long abc) {
        long total = x / a + x / b + x / c
                   - x / ab - x / ac - x / bc;
        if (abc > 0) {
            total += x / abc;
        }
        return total;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        long g = gcd(a, b);
        long quotient = a / g;
        // Prevent long overflow if LCM exceeds Long.MAX_VALUE
        if (b > Long.MAX_VALUE / quotient) {
            return Long.MAX_VALUE;
        }
        return quotient * b;
    }
}