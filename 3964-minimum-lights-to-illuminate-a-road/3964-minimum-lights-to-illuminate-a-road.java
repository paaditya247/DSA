
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 2];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                continue;
            }

            // Place additional bulb at i + 1 if possible
            int pos = Math.min(n - 1, i + 1);
            int right = Math.min(n - 1, pos + 1);

            ans++;

            // Update coverage for the new bulb
            diff[Math.max(0, pos - 1)]++;
            diff[right + 1]--;

            // Account for the new bulb's coverage immediately
            coverage++;
        }

        return ans;
    }
}
