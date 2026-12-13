class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 1 || nums.length == 0) {
            return nums.length;
        } 
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 1;

        for (int num : set) {
            if(!set.contains(num - 1)) {
                int counter = 1;
                while(set.contains(num + counter)) {
                    counter++;
                }
                                    longest = Math.max(counter,longest);
            }
        }

        return longest;
    }
}
