class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, HashSet<Integer>> rows = new HashMap<>();
        HashMap<Integer, HashSet<Integer>> cols = new HashMap<>();
        HashMap<String, HashSet<Integer>> squares = new HashMap<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                String squareKey = r / 3 + ", " + c / 3;
                char charVal = board[r][c];
                Integer val = Character.getNumericValue(charVal);

                if (charVal == '.') {
                    continue;
                }

                if (rows.computeIfAbsent(r, k -> new HashSet<>()).contains(val)
                    || cols.computeIfAbsent(c, k -> new HashSet<>()).contains(val)
                    || squares.computeIfAbsent(squareKey, k -> new HashSet<>()).contains(val)) {
                    return false;
                }

                rows.get(r).add(val);
                cols.get(c).add(val);
                squares.get(squareKey).add(val);
            }
        }

        return true;
    }
}
