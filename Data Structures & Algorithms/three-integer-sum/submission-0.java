class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<List<Integer>> seen = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int j = i + 1;
            while (j < nums.length) {
                int required = 0 - nums[i] - nums[j];
                if (map.containsKey(required) && map.get(required) != i && map.get(required) != j) {
                    List<Integer> result = new ArrayList<>();
                    result.addAll(List.of(required, nums[i], nums[j]));
                    Collections.sort(result);
                    if(!seen.contains(result)) {
                        seen.add(result);
                        results.add(result);
                    }
                }
                j++;
            }
        }

        return results;
    }
}
