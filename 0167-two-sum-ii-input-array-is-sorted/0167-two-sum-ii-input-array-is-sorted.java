class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int k = numbers.length-1;
        int i=0;
        while(i<=k){
                if(numbers[i]+numbers[k]==target) return new int[]{i+1,k+1};
                if(numbers[i]+numbers[k]>target) k--;
                else i++;
        }
        return new int[]{-1, -1};
    }
}