class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length <= 1)
            return nums.length;

        Arrays.sort(nums);
        int longest = 1;
        int counter = 1;

        for (int i = 0; i < nums.length - 1; i++) {
            int nextVal = nums[i + 1];
            if (nums[i] == nextVal) {
                continue;
            }
            if (nums[i] + 1 == nextVal) {
                counter++;
                longest = Math.max(longest, counter);
            } else {
                counter = 1;
            }
        }

        return longest;
    }
}
