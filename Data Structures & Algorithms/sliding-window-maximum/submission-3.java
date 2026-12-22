class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());

        int[] results = new int[nums.length - k + 1];

        for(int i = 0; i < k; i++) {
            max.offer(nums[i]);
        }

        results[0] = max.peek();

        for (int i = 0; i < nums.length - k; i++) {
            max.remove(nums[i]);
            max.offer(nums[i+k]);

            results[i + 1] = max.peek();
        }

        return results;
    }
}
