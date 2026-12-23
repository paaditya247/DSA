
import java.math.BigInteger;
import java.util.Arrays;

class Solution {

    public String smallestPalindrome(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder left = new StringBuilder();
        char middle = ' ';

        // Step 2: Build frequency of left half
        int[] half = new int[26];
        int total = 0;

        for (int i = 0; i < 26; i++) {

            half[i] = freq[i] / 2;
            total += half[i];

            if (freq[i] % 2 == 1) {
                middle = (char) ('a' + i);
            }
        }

        // Step 3: Calculate total distinct permutations
        BigInteger ways = factorial(total);

        for (int count : half) {
            ways = ways.divide(factorial(count));
        }

        BigInteger K = BigInteger.valueOf(k);

        // Not enough permutations
        if (ways.compareTo(K) < 0) {
            return "";
        }

        // Step 4: Construct k-th smallest left half
        for (int pos = 0; pos < total; pos++) {

            int remaining = total - pos;

            for (int i = 0; i < 26; i++) {

                if (half[i] == 0) {
                    continue;
                }

                // Number of permutations starting with this character
                BigInteger block = ways
                    .multiply(BigInteger.valueOf(half[i]))
                    .divide(BigInteger.valueOf(remaining));

                if (K.compareTo(block) > 0) {

                    // Skip this block
                    K = K.subtract(block);

                } else {

                    // Choose this character
                    left.append((char) ('a' + i));

                    half[i]--;

                    ways = block;

                    break;
                }
            }
        }

        // Step 5: Construct complete palindrome
        StringBuilder result = new StringBuilder();

        result.append(left);

        if (middle != ' ') {
            result.append(middle);
        }

        result.append(new StringBuilder(left).reverse());

        return result.toString();
    }

    private BigInteger factorial(int n) {

        BigInteger ans = BigInteger.ONE;

        for (int i = 2; i <= n; i++) {
            ans = ans.multiply(BigInteger.valueOf(i));
        }

        return ans;
    }
}
