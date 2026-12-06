import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> outgoing = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();
        for (int[] pair : pairs) {
            outgoing.computeIfAbsent(pair[0], key -> new ArrayDeque<>()).addLast(pair[1]);
            balance.merge(pair[0], 1, Integer::sum);
            balance.merge(pair[1], -1, Integer::sum);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }
        Deque<Integer> path = new ArrayDeque<>();
        path.push(start);
        int[][] result = new int[pairs.length][2];
        int index = pairs.length - 1;
        while (!path.isEmpty()) {
            Deque<Integer> neighbors = outgoing.get(path.peek());
            if (neighbors != null && !neighbors.isEmpty()) {
                path.push(neighbors.removeLast());
            } else {
                int end = path.pop();
                if (!path.isEmpty()) {
                    result[index][0] = path.peek();
                    result[index][1] = end;
                    index--;
                }
            }
        }
        return result;
    }
}