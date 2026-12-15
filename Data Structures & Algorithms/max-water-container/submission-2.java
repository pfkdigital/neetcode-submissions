class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int i = 0;
        int j = heights.length - 1;

        while (i < j) {
            int currentArea = calculateArea(heights[i], heights[j], i, j);
            maxArea = Math.max(currentArea,maxArea);

            if(heights[i] > heights[j]) {
                j--;
            } else if (heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }
        }

        return maxArea;
    }
    // public int maxArea(int[] heights) {
    //     int maxArea = 1;

    //     for(int i = 0; i < heights.length; i++) {
    //         for(int j = i + 1 ; j < heights.length; j++) {
    //             int currentArea = calculateArea(heights[i], heights[j],i,j);
    //             maxArea = Math.max(maxArea,currentArea);
    //         }
    //     }

    //     return maxArea;
    // }

    private int calculateArea(int a, int b, int idxA, int idxB) {
        int width = Math.abs(idxA - idxB);

        return width * Math.min(a, b);
    }
}
