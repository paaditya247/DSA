
class Solution {
public:
    int n, m;
    map<tuple<int, int, int>, bool> dp;

    bool solve(string &s1, string &s2,
               int i, int j, int diff) {

        if (i == n && j == m) {
            return diff == 0;
        }

        auto key = make_tuple(i, j, diff);

        if (dp.count(key))
            return dp[key];

        bool ans = false;

        // Case 1: Process digits in s1
        if (i < n && isdigit(s1[i])) {
            int num = 0;

            for (int k = i; k < n && k < i + 3
                 && isdigit(s1[k]); k++) {

                num = num * 10 + (s1[k] - '0');

                if (solve(s1, s2, k + 1, j,
                          diff + num))
                    return dp[key] = true;
            }
        }

        // Case 2: Process digits in s2
        if (j < m && isdigit(s2[j])) {
            int num = 0;

            for (int k = j; k < m && k < j + 3
                 && isdigit(s2[k]); k++) {

                num = num * 10 + (s2[k] - '0');

                if (solve(s1, s2, i, k + 1,
                          diff - num))
                    return dp[key] = true;
            }
        }

        // Case 3: s1 has extra wildcard characters
        if (diff > 0 && j < m &&
            isalpha(s2[j])) {

            ans = solve(s1, s2, i, j + 1,
                        diff - 1);
        }

        // Case 4: s2 has extra wildcard characters
        else if (diff < 0 && i < n &&
                 isalpha(s1[i])) {

            ans = solve(s1, s2, i + 1, j,
                        diff + 1);
        }

        // Case 5: Both characters must match
        else if (diff == 0 && i < n && j < m &&
                 isalpha(s1[i]) &&
                 isalpha(s2[j]) &&
                 s1[i] == s2[j]) {

            ans = solve(s1, s2, i + 1, j + 1, 0);
        }

        return dp[key] = ans;
    }

    bool possiblyEquals(string s1, string s2) {
        n = s1.size();
        m = s2.size();

        dp.clear();

        return solve(s1, s2, 0, 0, 0);
    }
};
