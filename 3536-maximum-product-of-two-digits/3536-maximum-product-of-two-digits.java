class Solution {
    public int maxProduct(int n) {
        int largest = 0, second = 0;
        while (n > 0) {
            int d = n % 10;
            if (d >= largest) { second = largest; largest = d; }
            else if (d > second) second = d;
            n /= 10;
        }
        return largest * second;
    }
}