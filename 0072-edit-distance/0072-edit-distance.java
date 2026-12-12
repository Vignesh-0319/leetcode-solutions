class Solution {
    public int minDistance(String word1, String word2) {
        int[] distance = new int[word2.length() + 1];
        for (int j = 0; j <= word2.length(); j++) {
            distance[j] = j;
        }
        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = distance[0];
            distance[0] = i;
            for (int j = 1; j <= word2.length(); j++) {
                int above = distance[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    distance[j] = diagonal;
                } else {
                    distance[j] = 1 + Math.min(diagonal, Math.min(above, distance[j - 1]));
                }
                diagonal = above;
            }
        }
        return distance[word2.length()];
    }
}