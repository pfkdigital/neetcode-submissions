class Solution {
    public String minWindow(String s, String t) {
        if(s.isEmpty() || t.isEmpty() || t.length() > s.length()) return "";

        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> have = new HashMap<>();
        AbstractMap.SimpleEntry<String, Integer> result = new AbstractMap.SimpleEntry<>("", Integer.MAX_VALUE);

        for (Character c : t.toCharArray()) {
            need.merge(c,1,Integer::sum);
        }

        int start = 0;
        for (int end = 0; end < s.length(); end += 1) {
            have.merge(s.charAt(end),1,Integer::sum);
            while(containsAll(have,need) && have.size() >= need.size()) {
                int length = end - start + 1;
                if (length < result.getValue()) {
                    result = new AbstractMap.SimpleEntry<>(s.substring(start, end + 1), length);
                }
                have.compute(s.charAt(start), (k,v) -> v == 1 ? null : v - 1);
                start++;
            }
        }

        return result.getKey();
    }


    private Boolean containsAll(HashMap<Character, Integer> have, HashMap<Character, Integer> need) {
        for (Map.Entry<Character, Integer> e : need.entrySet()) {
            if(have.getOrDefault(e.getKey(), 0) < e.getValue()) {
                return false;
            }
        }

        return true;
    }
}
