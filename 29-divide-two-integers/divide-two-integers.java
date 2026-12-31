class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean isNegative = (dividend < 0) ^ (divisor < 0);
        int remainder = dividend < 0 ? dividend : -dividend;
        int d = divisor < 0 ? divisor : -divisor;

        int quotient = 0;

        while (remainder <= d) {
            int chunk = d;
            int count = -1;

            while (chunk >= (Integer.MIN_VALUE >> 1) && remainder <= chunk + chunk) {
                chunk += chunk;
                count += count;
            }

            remainder -= chunk;
            quotient += count;
        }

        return isNegative ? quotient : -quotient;
    }
}