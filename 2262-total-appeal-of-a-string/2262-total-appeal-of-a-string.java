
class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];

        // Initialize previous positions to -1
        Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            int prev = last[ch];

            long contribution = (long)(i - prev) * (n - i);

            ans += contribution;

            last[ch] = i;
        }

        return ans;
    }
}
