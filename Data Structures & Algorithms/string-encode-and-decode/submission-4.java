class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String s : strs) {
            sb.append(s.length()).append("#").append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
      List<String> result = new ArrayList<>();
      int i = 0;
      while (i < str.length()) {
          int hash = str.indexOf('#', i);          // end of the length
          int len = Integer.parseInt(str.substring(i, hash));
          int start = hash + 1;
          result.add(str.substring(start, start + len));
          i = start + len;                         // jump to the next one
      }
      return result;
    }
}
