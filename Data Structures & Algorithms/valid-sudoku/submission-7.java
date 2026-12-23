class Solution {
    public boolean isValidSudoku(char[][] board) {
        return isValidRow(board) && isValidCol(board) && isQuadrantsValid(board);
    }
    public boolean isValidRow(char[][] board) {
        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if(board[i][j] == '.') continue;
                if (set.contains(board[i][j])) {
                    return false;
                }
                set.add(board[i][j]);
            }
        }

        return true;
    }

    public boolean isValidCol(char[][] board) {
        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if(board[j][i] == '.') continue;
                if (set.contains(board[j][i])) {
                    return false;
                }
                set.add(board[j][i]);
            }
        }

        return true;
    }

    public boolean isQuadrantsValid(char[][] board) {
        HashMap<String, HashSet<Character>> map = new HashMap<>();
        for(int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if(board[i][j] == '.') continue;
                String key = i / 3 + ", " + j / 3;
                if(!map.computeIfAbsent(key, (k) -> new HashSet<>()).add(board[i][j])) {
                    return false;
                }
            }
        }

        return true;
    }
}
