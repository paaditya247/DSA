
import java.util.*;

class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        // Store all positions of each character in word1.
        List<Integer>[] positions = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            positions[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            positions[word1.charAt(i) - 'a'].add(i);
        }

        // suf[i][0] = latest possible first index for an
        // exact embedding of word2[i...].
        //
        // suf[i][1] = latest possible first index for an
        // embedding with at most one mismatch.
        int[][] suf = new int[m + 1][2];

        // Empty suffix can start at the boundary n.
        suf[m][0] = n;
        suf[m][1] = n;

        // Build suffix feasibility from right to left.
        for (int i = m - 1; i >= 0; i--) {
            int c = word2.charAt(i) - 'a';
            List<Integer> list = positions[c];

            // Option 1: Match current character exactly.
            suf[i][0] = previousPosition(list, suf[i + 1][0]);

            int exact = previousPosition(list, suf[i + 1][1]);

            // Option 2: Use the one mismatch here,
            // so the remaining suffix must match exactly.
            int mismatch = suf[i + 1][0] - 1;

            suf[i][1] = Math.max(exact, mismatch);
        }

        // Construct lexicographically smallest answer.
        int[] ans = new int[m];

        int start = 0;
        int usedMismatch = 0;

        for (int i = 0; i < m; i++) {
            boolean found = false;

            for (int j = start; j < n; j++) {
                int mismatch =
                    word1.charAt(j) == word2.charAt(i) ? 0 : 1;

                int remaining = 1 - usedMismatch - mismatch;

                if (remaining < 0) {
                    continue;
                }

                // Remaining suffix must fit strictly after j.
                if (suf[i + 1][remaining] > j) {
                    ans[i] = j;
                    start = j + 1;
                    usedMismatch += mismatch;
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

    // Returns the largest position strictly smaller than limit.
    private int previousPosition(List<Integer> list, int limit) {
        int left = 0;
        int right = list.size() - 1;
        int answer = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (list.get(mid) < limit) {
                answer = list.get(mid);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return answer;
    }
}
