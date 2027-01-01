class Solution {
    public int findMin(int[] nums) {
        int st = 0;
        int end = nums.length - 1;
        int min = nums[0]; 
        
        while (st <= end) {
            if (nums[st] < nums[end]) {
                min = Math.min(min, nums[st]);
                end = end - 1;
            } else {
                min = Math.min(min, nums[end]);
                st = st + 1;
            }
        }
        return min;
    }
}
