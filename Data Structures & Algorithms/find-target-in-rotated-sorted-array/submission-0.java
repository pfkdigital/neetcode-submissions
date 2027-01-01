class Solution {
    public int search(int[] nums, int target) {
        int i = 0;
        int j = nums.length - 1;

        while(i < j) {
            int m = i + (j - i) / 2;

            if (nums[m] > nums[j]) {
                i = m + 1;
            } else {
                j = m;
            }
        }

        if(nums[i] == target) {
            return i;
        }

        int resultA = binarySearch(0,i - 1, nums, target);

        return resultA == -1 ? binarySearch(i, nums.length - 1,nums, target) : resultA; 
    }

    public int binarySearch(int start, int end,int[] nums, int target) {
        int i = start;
        int j = end;

        while(i <= j) {
            int m = i + (j - i) / 2;
            if(nums[m] < target) {
                i = m + 1;
            } else if (nums[m] > target) {
                j = m - 1;
            } else {
                return m;
            }
        }

        return -1;
    }
}
