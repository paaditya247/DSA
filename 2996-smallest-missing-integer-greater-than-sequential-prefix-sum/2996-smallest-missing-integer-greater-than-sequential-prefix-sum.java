
class Solution {
    public int missingInteger(int[] nums) {

        int sum = nums[0];

        // Calculate longest sequential prefix sum
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                sum += nums[i];
            } else {
                break;
            }
        }

        // Find smallest missing integer
        java.util.HashSet<Integer> set = new java.util.HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        while (set.contains(sum)) {
            sum++;
        }

        return sum;
    }
}
