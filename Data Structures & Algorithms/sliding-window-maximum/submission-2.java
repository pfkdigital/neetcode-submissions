class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
        List<Integer> result = new ArrayList<>();

        for(int i = 0; i < k; i++) {
            max.offer(nums[i]);
        }

        result.add(max.peek());

        for (int i = 0; i < nums.length - k; i++) {
            max.remove(nums[i]);
            max.offer(nums[i+k]);

            result.add(max.peek());
        }

        int[] results = new int[result.size()];

        for(int i = 0; i < result.size(); i++) {
            results[i] = result.get(i);
        }

        return results;
    }
}
