
class Solution {
    public int longestSubsequence(int[] nums) {

        int xor = 0;
        boolean hasNonZero = false;

        for (int num : nums) {
            xor ^= num;

            if (num != 0) {
                hasNonZero = true;
            }
        }

        // All elements are zero
        if (!hasNonZero) {
            return 0;
        }

        // Entire array has non-zero XOR
        if (xor != 0) {
            return nums.length;
        }

        // XOR is zero, remove one non-zero element
        return nums.length - 1;
    }
}
