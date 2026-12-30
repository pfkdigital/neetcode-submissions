class Solution {
    public int search(int[] nums, int target) {
        int i = 0;
        int j = nums.length - 1;

        while(i <= j) {
            int midx = Math.floorDiv(i + j, 2);
            int mval = nums[midx];

            if(mval > target) {
                j = midx - 1;
            } else if(mval < target) {
                i = midx + 1;
            } else {
                return midx;
            }
        }

        return -1;
    }
}