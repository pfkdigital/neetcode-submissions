class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        HashSet<Integer> seen = new HashSet<>();

        for (int num : nums) {
            seen.add(num);
        }

        for (int num : seen) {
            if(seen.contains(num - 1)) continue;

            int currentStreak = 1;

            while(seen.contains(num + currentStreak)) {
                currentStreak++;
            }

            longest = Math.max(currentStreak, longest);
        }

        return longest;
    }
}
