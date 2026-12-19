class Solution {
    public int characterReplacement(String s, int k) {
        // length of string - most common freq <= k
        int longest = 0;
        int start = 0;
        int mostFreq = 0;
        HashMap<Character, Integer> freq = new HashMap<>();

        for (int end = 0; end < s.length(); end++) {
            freq.compute(s.charAt(end), (key,v) -> v == null ? 1 : v + 1);

            while(end - start + 1 - mostFreqEntry(freq) > k) {
                freq.compute(s.charAt(start), (key,v) -> v == 1 ? null : v - 1);
                start++;
            }

            longest = Math.max(longest, end - start + 1);
        }

        return longest; 
    }

    private int mostFreqEntry(HashMap<Character, Integer> freq) {
        int mostFreq = 0;

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            mostFreq = Math.max(mostFreq, entry.getValue());
        }

        return mostFreq;
    }
}