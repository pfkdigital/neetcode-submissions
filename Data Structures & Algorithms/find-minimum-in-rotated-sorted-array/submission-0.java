class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;

        while(l < r) {
            int midx = l + (r - l) / 2;
            if(nums[midx] > nums[r]) {
                l = midx + 1;
            } else {
                r = midx;
            }
        }

        return nums[r];
    }
}
