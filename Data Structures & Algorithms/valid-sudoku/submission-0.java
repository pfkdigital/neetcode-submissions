class Solution {
    public boolean isValidSudoku(char[][] board) {
        return checkRow(board) && checkCol(board) && checkAllQuadrant(board);
    }

    private boolean checkRow(char[][] board) {
        for (char[] row : board) {
            HashSet<Integer> set = new HashSet<>();
            for (char c : row) {
                if(c == '.') {
                    continue;
                }
                Integer val = Character.getNumericValue(c);
                if (set.contains(val)) {
                    return false;
                }
                set.add(val);
            }
        }

        return true;
    }

    private boolean checkCol(char[][] board) {
        for(int i = 0; i < board.length; i++) {
            HashSet<Integer> set = new HashSet<>();
            for(int j = 0; j < board.length; j++) {
                if(board[j][i] == '.') {
                    continue;
                }
                Integer val = Character.getNumericValue(board[j][i]);
                if(set.contains(val)) {
                    return false;
                }
                set.add(val);
            }
        }

        return true;
    }

    private boolean checkAllQuadrant(char[][] board) {
        for(int i = 0; i < board.length; i += 3) {
            for(int j = 0; j < board.length; j += 3) {
                if(!checkQuadrant(board, i, j)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean checkQuadrant(char[][] board, int startRow, int startCol) {
        HashSet<Integer> set = new HashSet<>();
        for(int r = startRow; r < startRow + 3; r++) {
            for(int c = startCol; c < startCol + 3; c++) {
                if(board[r][c] == '.') {
                    continue;
                }
                Integer val = Character.getNumericValue(board[r][c]);
                if(set.contains(val)) {
                    return false;
                }
                set.add(val);
            }
        }

        return true;
    }
}