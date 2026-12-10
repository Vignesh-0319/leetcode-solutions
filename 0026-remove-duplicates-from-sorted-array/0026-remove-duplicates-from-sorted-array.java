class Solution {
    public int removeDuplicates(int[] nums) {
        int r = 1;
        for(int i=1; i<nums.length; i++){
            if(nums[i-1]==nums[i])continue;
            nums[r]=nums[i];
            r++;
        }
        return r;
    }
}