class Solution {
    public int trap(int[] height) {
        if (height.length == 0)
            return 0;

        int[] maxLeft = new int[height.length];
        int[] maxRight = new int[height.length];

        maxLeft[0] = height[0];
        for(int i = 1; i < height.length; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], height[i]);
        }

        maxRight[height.length - 1] = height[height.length - 1];
        for(int i = height.length - 2; i >= 0; i--) {
            maxRight[i] = Math.max(height[i], maxRight[i + 1]);
        }

        int res = 0;
        for(int i = 0; i < height.length; i++) {
            int result = Math.min(maxLeft[i], maxRight[i]) - height[i];
            if(result > 0) {
                res += result;
            }
        }

        return res;
    }
    // public int trap(int[] height) {
    //     if (height.length == 0)
    //         return 0;

    //     int trappedWater = 0;

    //     for (int i = 0; i < height.length; i++) {
    //         if (i == 0 || i == height.length - 1) {
    //             continue;
    //         }

    //         int maxHeightLeft = 0;
    //         for (int l = i - 1; l >= 0; l--) {
    //             maxHeightLeft = Math.max(height[l], maxHeightLeft);
    //         }

    //         int maxHeightRight = 0;
    //         for (int r = i + 1; r < height.length; r++) {
    //             maxHeightRight = Math.max(height[r], maxHeightRight);
    //         }

    //         int result = Math.min(maxHeightLeft, maxHeightRight) - height[i];

    //         if (result > 0) {
    //             trappedWater += result;
    //         }
    //     }

    //     return trappedWater;
    // }
}
