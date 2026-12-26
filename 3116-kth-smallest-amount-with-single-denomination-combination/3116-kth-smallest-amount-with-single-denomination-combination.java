class Solution {

    public long findKthSmallest(int[] coins, int k) {
        long low = 1;
        long minCoin = Integer.MAX_VALUE;

        for (int coin : coins) {
            minCoin = Math.min(minCoin, coin);
        }

        long high = minCoin * k;

        while (low < high) {
            long mid = low + (high - low) / 2;

            if (countAmounts(coins, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private long countAmounts(int[] coins, long x) {
        long total = 0;
        int n = coins.length;

        // Iterate through every non-empty subset
        for (int mask = 1; mask < (1 << n); mask++) {

            long lcm = 1;
            int bits = 0;
            boolean tooLarge = false;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {

                    long gcd = gcd(lcm, coins[i]);

                    // Avoid overflow
                    lcm = (lcm / gcd) * coins[i];

                    if (lcm > x) {
                        tooLarge = true;
                        break;
                    }

                    bits++;
                }
            }

            if (tooLarge) {
                continue;
            }

            long contribution = x / lcm;

            // Odd subset: add
            // Even subset: subtract
            if (bits % 2 == 1) {
                total += contribution;
            } else {
                total -= contribution;
            }
        }

        return total;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}