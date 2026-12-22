
class Solution {
public:
    string smallestPalindrome(string s) {
        int freq[26] = {0};

        // Count character frequencies
        for (char c : s) {
            freq[c - 'a']++;
        }

        string half = "";
        string mid = "";

        // Build first half in sorted order
        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 == 1) {
                mid = char('a' + i);
            }

            for (int j = 0; j < freq[i] / 2; j++) {
                half += char('a' + i);
            }
        }

        // Construct palindrome
        string rev = half;
        reverse(rev.begin(), rev.end());

        return half + mid + rev;
    }
};
