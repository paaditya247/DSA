
import java.util.Arrays;

class Solution {
    public int minimumPushes(String word) {

        int[] freq = new int[26];

        // Step 1: Count frequency
        for (char ch : word.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 2: Sort frequencies
        Arrays.sort(freq);

        int ans = 0;

        // Step 3: Assign minimum push cost
        for (int i = 25; i >= 0; i--) {

            if (freq[i] == 0) {
                break;
            }

            int pushes = ((25 - i) / 8) + 1;

            ans += freq[i] * pushes;
        }

        return ans;
    }
}
