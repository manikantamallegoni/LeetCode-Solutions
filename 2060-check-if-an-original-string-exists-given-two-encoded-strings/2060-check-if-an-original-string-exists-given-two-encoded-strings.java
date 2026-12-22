import java.util.*;

class Solution {
    private String s1, s2;
    private int n1, n2;
    private Map<Long, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        long key = (((long) i) << 32) | (((long) j) << 16) | (diff + 2000L);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        // 1. Expand consecutive digits in s1
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            for (int[] opt : parseLengths(s1, i)) {
                if (dfs(opt[0], j, diff + opt[1])) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand consecutive digits in s2
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            for (int[] opt : parseLengths(s2, j)) {
                if (dfs(i, opt[0], diff - opt[1])) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Match / consume letters against diff
        else {
            if (diff > 0 && j < n2 && Character.isLetter(s2.charAt(j))) {
                ans = dfs(i, j + 1, diff - 1);
            } else if (diff < 0 && i < n1 && Character.isLetter(s1.charAt(i))) {
                ans = dfs(i + 1, j, diff + 1);
            } else if (diff == 0 && i < n1 && j < n2
                    && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        }

        memo.put(key, ans);
        return ans;
    }

    // Returns pairs of [nextIndex, totalLength] for digits starting at idx
    private List<int[]> parseLengths(String s, int idx) {
        List<int[]> res = new ArrayList<>();
        int end = idx;
        while (end < s.length() && Character.isDigit(s.charAt(end))) {
            end++;
        }
        int len = end - idx;
        // Bitmask over split positions between consecutive digits
        for (int mask = 0; mask < (1 << (len - 1)); mask++) {
            int sum = 0;
            int cur = s.charAt(idx) - '0';
            for (int k = 0; k < len - 1; k++) {
                if ((mask & (1 << k)) != 0) {
                    sum += cur;
                    cur = s.charAt(idx + k + 1) - '0';
                } else {
                    cur = cur * 10 + (s.charAt(idx + k + 1) - '0');
                }
            }
            sum += cur;
            res.add(new int[]{end, sum});
        }
        return res;
    }
}