class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        String ans = "";
        int minLen = Integer.MAX_VALUE;

        int left = 0;
        int ones = 0;

        for (int right = 0; right < s.length(); right++) {

            if (s.charAt(right) == '1') {
                ones++;
            }

            // When we have more than k ones, shrink the window
            while (ones > k) {
                if (s.charAt(left) == '1') {
                    ones--;
                }
                left++;
            }

            // Try to shrink while keeping exactly k ones
            while (ones == k) {
                int len = right - left + 1;
                String current = s.substring(left, right + 1);

                if (len < minLen ||
                    (len == minLen && current.compareTo(ans) < 0)) {
                    minLen = len;
                    ans = current;
                }

                if (s.charAt(left) == '1') {
                    ones--;
                }
                left++;
            }
        }

        return ans;
    }
}