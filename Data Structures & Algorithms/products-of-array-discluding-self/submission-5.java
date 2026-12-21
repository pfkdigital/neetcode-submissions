class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        int zeroPresent = 0;

        for(int num : nums) {
            if(num != 0) {
                product *= num;
            } else {
                zeroPresent++;
            }
        }

        int[] result = new int[nums.length];

        if(zeroPresent > 1) {
            return result;
        }

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                result[i] = product;
            } else {
                result[i] = zeroPresent > 0 ? 0 : product / nums[i];
            }
        }

        return result;
    }
}