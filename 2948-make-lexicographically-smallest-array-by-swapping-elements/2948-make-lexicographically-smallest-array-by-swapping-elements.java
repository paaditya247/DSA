import java.util.*;

class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;

        // Store values with their original indices
        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        // Sort by value
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[n];

        int i = 0;

        while (i < n) {
            int j = i;

            // Find the complete connected group
            while (j + 1 < n &&
                   (long) arr[j + 1][0] - arr[j][0] <= limit) {
                j++;
            }

            // Collect original indices of this group
            List<Integer> indices = new ArrayList<>();

            for (int p = i; p <= j; p++) {
                indices.add(arr[p][1]);
            }

            // Sort indices to assign smallest values first
            Collections.sort(indices);

            // Assign sorted values to sorted original indices
            for (int p = i; p <= j; p++) {
                result[indices.get(p - i)] = arr[p][0];
            }

            i = j + 1;
        }

        return result;
    }
}