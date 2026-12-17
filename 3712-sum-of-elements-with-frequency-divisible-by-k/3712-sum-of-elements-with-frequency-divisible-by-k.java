import java.util.*;
class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        Map<Integer,Integer> count = new HashMap<>();
        for (int x : nums) count.put(x, count.getOrDefault(x, 0) + 1);
        int sum = 0;
        for (int x : nums) if (count.get(x) % k == 0) sum += x;
        return sum;
    }
}