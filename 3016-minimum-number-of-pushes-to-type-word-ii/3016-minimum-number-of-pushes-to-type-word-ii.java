
import java.util.*;

class Solution {
    public int minimumPushes(String word) {
        int[] freq = new int[26];

        // Count frequency of each letter
        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies in descending order
        Arrays.sort(freq);

        int ans = 0;

        // Assign minimum pushes to highest frequencies
        for (int i = 0; i < 26; i++) {
            int f = freq[25 - i];

            if (f == 0) {
                break;
            }

            ans += f * (i / 8 + 1);
        }

        return ans;
    }
}
