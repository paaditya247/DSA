
class Solution {
public:
    string smallestPalindrome(string s) {

        vector<int> freq(26, 0);

        // Count frequency
        for(char c : s) {
            freq[c - 'a']++;
        }

        string first = "";
        string middle = "";

        // Build smallest first half
        for(int i = 0; i < 26; i++) {

            for(int j = 0; j < freq[i] / 2; j++) {
                first += char('a' + i);
            }

            // Find middle character
            if(freq[i] % 2 == 1) {
                middle = char('a' + i);
            }
        }

        // Build palindrome
        string second = first;
        reverse(second.begin(), second.end());

        return first + middle + second;
    }
};
