
class Solution {
public:

    long long countWays(vector<int>& freq, int n, long long k) {

        long long ways = 1;

        for(int i = 0; i < 26; i++) {

            for(int j = 1; j <= freq[i]; j++) {

                ways = ways * (n - freq[i] + j) / j;

                if(ways >= k)
                    return k;
            }

            n -= freq[i];
        }

        return ways;
    }

    string smallestPalindrome(string s, int k) {

        vector<int> freq(26, 0);

        for(char c : s) {
            freq[c - 'a']++;
        }

        vector<int> half(26);
        string mid = "";

        int n = 0;

        for(int i = 0; i < 26; i++) {

            half[i] = freq[i] / 2;
            n += half[i];

            if(freq[i] % 2 == 1) {
                mid = char('a' + i);
            }
        }

        string left = "";

        long long ways = countWays(half, n, k);

        if(ways < k)
            return "";

        for(int pos = 0; pos < n; pos++) {

            for(int c = 0; c < 26; c++) {

                if(half[c] == 0)
                    continue;

                half[c]--;

                long long block = countWays(
                    half, n - pos - 1, k
                );

                if(k > block) {

                    k -= block;
                    half[c]++;

                }
                else {

                    left += char('a' + c);
                    break;
                }
            }
        }

        string right = left;
        reverse(right.begin(), right.end());

        return left + mid + right;
    }
};
