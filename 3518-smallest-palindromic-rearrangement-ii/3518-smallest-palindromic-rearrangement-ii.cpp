
class Solution {
public:

    long long cappedChoose(int n, int r, long long cap) {
        r = min(r, n - r);

        long long ans = 1;

        for (int i = 1; i <= r; i++) {
            ans = ans * (n - i + 1) / i;

            if (ans >= cap)
                return cap;
        }

        return ans;
    }

    long long countWays(vector<int>& freq, long long cap) {
        int remaining = 0;

        for (int x : freq)
            remaining += x;

        long long ways = 1;

        for (int x : freq) {
            if (x == 0) continue;

            long long combinations =
                cappedChoose(remaining, x, cap);

            ways = min(cap, ways * combinations);

            remaining -= x;

            if (ways >= cap)
                return cap;
        }

        return ways;
    }

    string smallestPalindrome(string s, int k) {
        vector<int> freq(26, 0);

        for (char c : s)
            freq[c - 'a']++;

        string half = "";
        string mid = "";

        // Build half frequencies
        vector<int> cnt(26, 0);

        for (int i = 0; i < 26; i++) {
            cnt[i] = freq[i] / 2;

            if (freq[i] % 2 == 1)
                mid = char('a' + i);
        }

        // Check total possible arrangements
        if (countWays(cnt, k) < k)
            return "";

        int remaining = accumulate(
            cnt.begin(), cnt.end(), 0
        );

        // Construct the k-th smallest half
        while (remaining > 0) {

            for (int i = 0; i < 26; i++) {

                if (cnt[i] == 0)
                    continue;

                cnt[i]--;

                long long ways = countWays(cnt, k);

                if (ways >= k) {
                    half += char('a' + i);
                    remaining--;
                    break;
                }

                k -= ways;
                cnt[i]++;
            }
        }

        string rev = half;
        reverse(rev.begin(), rev.end());

        return half + mid + rev;
    }
};
