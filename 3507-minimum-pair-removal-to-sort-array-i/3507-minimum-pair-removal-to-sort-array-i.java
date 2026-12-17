import java.util.*;
class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Long> a = new ArrayList<>();
        for (int x : nums) a.add((long)x);
        int ops = 0;
        while (true) {
            boolean sorted = true;
            for (int i = 1; i < a.size(); i++) if (a.get(i) < a.get(i - 1)) { sorted = false; break; }
            if (sorted) return ops;
            int best = 0;
            long min = a.get(0) + a.get(1);
            for (int i = 1; i + 1 < a.size(); i++) {
                long sum = a.get(i) + a.get(i + 1);
                if (sum < min) { min = sum; best = i; }
            }
            a.set(best, min);
            a.remove(best + 1);
            ops++;
        }
    }
}