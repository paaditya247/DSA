
class Solution {

    private static final int[][] FACTORS = {
        {0, 0, 0, 0}, // 0
        {0, 0, 0, 0}, // 1
        {1, 0, 0, 0}, // 2
        {0, 1, 0, 0}, // 3
        {2, 0, 0, 0}, // 4
        {0, 0, 1, 0}, // 5
        {1, 1, 0, 0}, // 6
        {0, 0, 0, 1}, // 7
        {3, 0, 0, 0}, // 8
        {0, 2, 0, 0}  // 9
    };

    public String smallestNumber(String num, long t) {

        // Factorize t into powers of 2, 3, 5 and 7
        int a = 0, b = 0, c = 0, d = 0;

        while (t % 2 == 0) {
            a++;
            t /= 2;
        }

        while (t % 3 == 0) {
            b++;
            t /= 3;
        }

        while (t % 5 == 0) {
            c++;
            t /= 5;
        }

        while (t % 7 == 0) {
            d++;
            t /= 7;
        }

        // Other prime factors cannot be formed
        if (t != 1) {
            return "-1";
        }

        int n = num.length();

        // Prefix factor counts
        int[][] pref = new int[n + 1][4];
        boolean[] zero = new boolean[n + 1];

        for (int i = 0; i < n; i++) {
            int digit = num.charAt(i) - '0';

            for (int j = 0; j < 4; j++) {
                pref[i + 1][j] =
                    pref[i][j] + FACTORS[digit][j];
            }

            zero[i + 1] = zero[i] || digit == 0;
        }

        // Check whether num itself is valid
        if (!zero[n] &&
            pref[n][0] >= a &&
            pref[n][1] >= b &&
            pref[n][2] >= c &&
            pref[n][3] >= d) {

            return num;
        }

        // Find the smallest valid number of the same length
        for (int i = n - 1; i >= 0; i--) {

            // Prefix must remain zero-free
            if (zero[i]) {
                continue;
            }

            int original = num.charAt(i) - '0';

            for (int digit = original + 1; digit <= 9; digit++) {

                int na = Math.max(0,
                    a - pref[i][0] - FACTORS[digit][0]);

                int nb = Math.max(0,
                    b - pref[i][1] - FACTORS[digit][1]);

                int nc = Math.max(0,
                    c - pref[i][2] - FACTORS[digit][2]);

                int nd = Math.max(0,
                    d - pref[i][3] - FACTORS[digit][3]);

                int remaining = n - i - 1;

                if (minDigits(na, nb, nc, nd) <= remaining) {

                    String suffix = build(na, nb, nc, nd, remaining);

                    return num.substring(0, i)
                            + digit + suffix;
                }
            }
        }

        // No valid number of the same length.
        // Construct the smallest valid longer number.
        int length = Math.max(n + 1, minDigits(a, b, c, d));

        return build(a, b, c, d, length);
    }

    // Minimum number of digits needed to cover all factors
    private int minDigits(int a, int b, int c, int d) {

        int best = Integer.MAX_VALUE;

        // 5 and 7 each require their own digit.
        // A digit 6 contributes one factor of 2 and one of 3.
        for (int mixed = 0; mixed <= Math.min(a, b); mixed++) {

            int twos = (a - mixed + 2) / 3;
            int threes = (b - mixed + 1) / 2;

            int total = mixed + twos + threes + c + d;

            best = Math.min(best, total);
        }

        return best;
    }

    // Build the lexicographically smallest zero-free suffix
    private String build(int a, int b, int c, int d, int length) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < length; i++) {

            for (int digit = 1; digit <= 9; digit++) {

                int na = Math.max(0, a - FACTORS[digit][0]);
                int nb = Math.max(0, b - FACTORS[digit][1]);
                int nc = Math.max(0, c - FACTORS[digit][2]);
                int nd = Math.max(0, d - FACTORS[digit][3]);

                int remaining = length - i - 1;

                if (minDigits(na, nb, nc, nd) <= remaining) {

                    result.append(digit);

                    a = na;
                    b = nb;
                    c = nc;
                    d = nd;

                    break;
                }
            }
        }

        return result.toString();
    }
}
