import java.util.*;
class Solution {
    public int sumCounts(List<Integer> nums) {
        int total = 0, n = nums.size();
        for (int i = 0; i < n; i++) {
            Set<Integer> distinct = new HashSet<>();
            for (int j = i; j < n; j++) {
                distinct.add(nums.get(j));
                total += distinct.size() * distinct.size();
            }
        }
        return total;
    }
}