import java.util.*;
class Solution {
    private String a, b;
    private Set<Long> failed;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1; b = s2; failed = new HashSet<>();
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == a.length() && j == b.length()) return diff == 0;
        long key = (((long) i * 41 + j) * 80001L) + diff + 40000L;
        if (failed.contains(key)) return false;
        if (i < a.length() && Character.isDigit(a.charAt(i))) {
            int value = 0;
            for (int p = i; p < a.length() && p < i + 3 && Character.isDigit(a.charAt(p)); p++) {
                value = value * 10 + a.charAt(p) - '0';
                if (dfs(p + 1, j, diff + value)) return true;
            }
        }
        if (j < b.length() && Character.isDigit(b.charAt(j))) {
            int value = 0;
            for (int p = j; p < b.length() && p < j + 3 && Character.isDigit(b.charAt(p)); p++) {
                value = value * 10 + b.charAt(p) - '0';
                if (dfs(i, p + 1, diff - value)) return true;
            }
        }
        if (diff > 0 && j < b.length() && !Character.isDigit(b.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) return true;
        } else if (diff < 0 && i < a.length() && !Character.isDigit(a.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) return true;
        } else if (diff == 0 && i < a.length() && j < b.length() && !Character.isDigit(a.charAt(i)) && !Character.isDigit(b.charAt(j)) && a.charAt(i) == b.charAt(j)) {
            if (dfs(i + 1, j + 1, 0)) return true;
        }
        failed.add(key);
        return false;
    }
}