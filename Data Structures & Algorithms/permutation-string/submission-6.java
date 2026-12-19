class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.isEmpty() || s2.isEmpty()) return false;
        if(s1.length() > s2.length()) return false;

        int[] window = new int[26];
        int[] need = new int[26];
        int k = s1.length();

        for(int i = 0; i < k; i++) {
            need[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(window,need)) {
            return true;
        }

        for (int i = 0; i < s2.length() - k; i++) {
            window[s2.charAt(i) - 'a']--;
            window[s2.charAt(i + k) - 'a']++;

            if(Arrays.equals(window,need)) {
                return true;
            }
        }
  
        return false;
    }
}
