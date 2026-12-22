class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()) return "";

        HashMap<Character, Integer> mapT = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for (Character c : t.toCharArray()) {
            mapT.merge(c, 1, Integer::sum);
        }

        int[] resultArr = new int[]{-1,-1};
        int resLength = Integer.MAX_VALUE;

        int need = mapT.size();
        int have = 0;

        int l = 0;
        for(int r = 0; r < s.length(); r++) {
            char end = s.charAt(r);
            window.compute(end, (k,v) -> v == null ? 1 : v + 1);
            if(mapT.containsKey(end) && window.get(end).equals(mapT.get(end))) {
                have++;
            }

            while(have == need) {
                int currentLength = r - l + 1;
                if(currentLength < resLength) {
                    resultArr[0] = l;
                    resultArr[1] = r;
                    resLength = currentLength;
                }

                char start = s.charAt(l);
                window.compute(start, (k,v) -> v == 1 ? null : v - 1);
                if(mapT.containsKey(start) && window.getOrDefault(start, 0) < mapT.get(start)) {
                    have--;
                }
                l++;
            }
        }

        return resLength == Integer.MAX_VALUE ? "" : s.substring(resultArr[0], resultArr[1] + 1); 
    }
}
