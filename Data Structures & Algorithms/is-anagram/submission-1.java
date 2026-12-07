class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        HashMap<Character,Integer> mapOne = new HashMap<>();
        HashMap<Character,Integer> mapTwo = new HashMap<>();

        for(Character c : s.toCharArray()) {
            mapOne.compute(c,(k,v) -> v == null ? 1 : v + 1);
        }
        for(Character c : t.toCharArray()) {
            mapTwo.compute(c,(k,v) -> v == null ? 1 : v + 1);
        }

        return mapOne.equals(mapTwo);
    }
}
