class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        HashMap<Character, Integer> mapS = new HashMap<>();
        HashMap<Character, Integer> mapT = new HashMap<>();

        for (char c : s.toCharArray()) {
            mapS.compute(c, (k, v) -> v == null ? 1 : v + 1);
        }

        for (char c : t.toCharArray()) {
            mapT.compute(c, (k, v) -> v == null ? 1 : v + 1);
        }

        for(char c : mapS.keySet()) {
            if(!mapS.get(c).equals(mapT.get(c))) {
                return false;
            }
        }

        return true;
    }
}
