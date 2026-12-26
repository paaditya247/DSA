
class Solution {
    public boolean stoneGameIX(int[] stones) {

        int zero = 0;
        int one = 0;
        int two = 0;

        // Count remainders
        for (int stone : stones) {
            int rem = stone % 3;

            if (rem == 0) {
                zero++;
            } else if (rem == 1) {
                one++;
            } else {
                two++;
            }
        }

        // If number of zero-remainder stones is even
        if (zero % 2 == 0) {
            return one > 0 && two > 0;
        }

        // If number of zero-remainder stones is odd
        return Math.abs(one - two) > 2;
    }
}
