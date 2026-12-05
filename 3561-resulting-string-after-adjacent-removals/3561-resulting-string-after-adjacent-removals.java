class Solution {
    public String resultingString(String s) {
        StringBuilder remaining = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char next = s.charAt(i);
            int size = remaining.length();
            if (size > 0) {
                int distance = Math.abs(remaining.charAt(size - 1) - next);
                if (distance == 1 || distance == 25) {
                    remaining.setLength(size - 1);
                    continue;
                }
            }
            remaining.append(next);
        }
        return remaining.toString();
    }
}