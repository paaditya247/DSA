
class Solution {
    public String smallestPalindrome(String s) {

        int[] freq = new int[26];

        // Step 1: Count frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder left = new StringBuilder();
        char middle = ' ';

        // Step 2: Build left half in sorted order
        for (int i = 0; i < 26; i++) {

            char ch = (char) ('a' + i);

            if (freq[i] % 2 == 1) {
                middle = ch;
            }

            for (int j = 0; j < freq[i] / 2; j++) {
                left.append(ch);
            }
        }

        // Step 3: Construct palindrome
        StringBuilder right = new StringBuilder(left).reverse();

        if (middle != ' ') {
            left.append(middle);
        }

        left.append(right);

        return left.toString();
    }
}
