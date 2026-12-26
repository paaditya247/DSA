
class Solution {

    class SegmentTree {
        int n;
        int[] len, prefix, suffix, best;
        char[] leftChar, rightChar;

        SegmentTree(String s) {
            n = s.length();

            len = new int[4 * n];
            prefix = new int[4 * n];
            suffix = new int[4 * n];
            best = new int[4 * n];

            leftChar = new char[4 * n];
            rightChar = new char[4 * n];

            build(1, 0, n - 1, s);
        }

        void build(int node, int start, int end, String s) {
            if (start == end) {
                len[node] = 1;
                prefix[node] = 1;
                suffix[node] = 1;
                best[node] = 1;

                leftChar[node] = s.charAt(start);
                rightChar[node] = s.charAt(start);
                return;
            }

            int mid = (start + end) / 2;

            build(node * 2, start, mid, s);
            build(node * 2 + 1, mid + 1, end, s);

            merge(node);
        }

        void merge(int node) {
            int l = node * 2;
            int r = node * 2 + 1;

            len[node] = len[l] + len[r];

            leftChar[node] = leftChar[l];
            rightChar[node] = rightChar[r];

            boolean same = rightChar[l] == leftChar[r];

            prefix[node] = prefix[l];

            if (same && prefix[l] == len[l]) {
                prefix[node] += prefix[r];
            }

            suffix[node] = suffix[r];

            if (same && suffix[r] == len[r]) {
                suffix[node] += suffix[l];
            }

            best[node] = Math.max(best[l], best[r]);

            if (same) {
                best[node] = Math.max(
                    best[node],
                    suffix[l] + prefix[r]
                );
            }
        }

        void update(int node, int start, int end,
                    int index, char ch) {

            if (start == end) {
                leftChar[node] = ch;
                rightChar[node] = ch;

                prefix[node] = 1;
                suffix[node] = 1;
                best[node] = 1;
                return;
            }

            int mid = (start + end) / 2;

            if (index <= mid) {
                update(node * 2, start, mid, index, ch);
            } else {
                update(node * 2 + 1, mid + 1, end, index, ch);
            }

            merge(node);
        }

        void update(int index, char ch) {
            update(1, 0, n - 1, index, ch);
        }

        int getBest() {
            return best[1];
        }
    }

    public int[] longestRepeating(String s,
                                  String queryCharacters,
                                  int[] queryIndices) {

        int k = queryIndices.length;
        int[] ans = new int[k];

        SegmentTree tree = new SegmentTree(s);

        for (int i = 0; i < k; i++) {

            tree.update(
                queryIndices[i],
                queryCharacters.charAt(i)
            );

            ans[i] = tree.getBest();
        }

        return ans;
    }
}
