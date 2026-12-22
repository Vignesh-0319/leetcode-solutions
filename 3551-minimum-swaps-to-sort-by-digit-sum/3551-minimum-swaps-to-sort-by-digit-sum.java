import java.util.*;
class Solution {
    public int minSwaps(int[] nums) {
        Integer[] sorted = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) sorted[i] = nums[i];
        Arrays.sort(sorted, (a, b) -> {
            int sa = digitSum(a), sb = digitSum(b);
            return sa != sb ? Integer.compare(sa, sb) : Integer.compare(a, b);
        });
        Map<Integer, Integer> target = new HashMap<>();
        for (int i = 0; i < sorted.length; i++) target.put(sorted[i], i);
        boolean[] seen = new boolean[nums.length];
        int swaps = 0;
        for (int i = 0; i < nums.length; i++) {
            if (seen[i] || target.get(nums[i]) == i) continue;
            int length = 0, cur = i;
            while (!seen[cur]) {
                seen[cur] = true;
                cur = target.get(nums[cur]);
                length++;
            }
            swaps += length - 1;
        }
        return swaps;
    }
    private int digitSum(int x) {
        int sum = 0;
        while (x > 0) { sum += x % 10; x /= 10; }
        return sum;
    }
}