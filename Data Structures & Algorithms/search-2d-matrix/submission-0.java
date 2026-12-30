class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = findCol(matrix, target);

        return row == -1 ? false : findVal(matrix[row], target);
    }

    public Integer findCol(int[][] matrix, int target) {
        int i = 0;
        int j = matrix.length - 1;

        while (i <= j) {
            int midx = Math.floorDiv(i + j, 2);
            int[] mRow = matrix[midx];

            if (mRow[0] > target) {
                j = midx - 1;
            } else if (mRow[mRow.length - 1] < target) {
                i = midx + 1;
            } else {
                return midx;
            }
        }

        return -1;
    }

    public boolean findVal(int[] matrix, int target) {
        int i = 0;
        int j = matrix.length - 1;

        while (i <= j) {
            int midx = Math.floorDiv(i + j, 2);
            int mval = matrix[midx];

            if (mval < target) {
                i = midx + 1;
            } else if (mval > target) {
                j = midx - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
