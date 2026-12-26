
class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        // exact[i]: earliest unmatched position in word2
        // when matching word2 exactly in word1[i...].
        int[] exact = new int[n + 1];

        // one[i]: earliest unmatched position in word2
        // when allowing at most one mismatch.
        int[] one = new int[n + 1];

        exact[n] = m;
        one[n] = m;

        // Build suffix information from right to left.
        for (int i = n - 1; i >= 0; i--) {
            char ch = word1.charAt(i);

            // Match without using a mismatch.
            exact[i] = exact[i + 1];

            if (exact[i] > 0 &&
                ch == word2.charAt(exact[i] - 1)) {
                exact[i]--;
            }

            // Match using at most one mismatch.
            one[i] = one[i + 1];

            if (one[i + 1] > 0 &&
                ch == word2.charAt(one[i + 1] - 1)) {

                one[i] = one[i + 1] - 1;

            } else if (exact[i + 1] > 0 &&
                       ch != word2.charAt(exact[i + 1] - 1)) {

                one[i] = Math.min(
                    one[i],
                    exact[i + 1] - 1
                );
            }
        }

        int[] ans = new int[m];
        int prev = -1;
        boolean usedMismatch = false;

        // Greedily choose the smallest possible index.
        for (int j = 0; j < m; j++) {
            boolean found = false;

            for (int i = prev + 1; i < n; i++) {
                char ch = word1.charAt(i);
                char target = word2.charAt(j);

                boolean canChoose;

                if (ch == target) {
                    // Matching character.
                    if (usedMismatch) {
                        canChoose = exact[i + 1] <= j + 1;
                    } else {
                        canChoose = one[i + 1] <= j + 1;
                    }
                } else {
                    // Mismatch: we must still have our allowance.
                    canChoose = !usedMismatch &&
                                exact[i + 1] <= j + 1;
                }

                if (canChoose) {
                    ans[j] = i;
                    prev = i;

                    if (ch != target) {
                        usedMismatch = true;
                    }

                    found = true;
                    break;
                }
            }

            if (!found) {
                return new int[0];
            }
        }

        return ans;
    }
}
