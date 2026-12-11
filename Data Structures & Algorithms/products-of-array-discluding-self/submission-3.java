class Solution {

    //Brute Force
    // public int[] productExceptSelf(int[] nums) {
    //     int[] res = new int[nums.length];
    //     for(int i = 0; i < nums.length; i++) {
    //         int product = 1;
    //         for(int j = 0; j < nums.length; j++) {
    //             if(i != j) {
    //                 product *= nums[j];
    //             }
    //         }
    //         res[i] = product;
    //     }

    //     return res;
    // }


    // [1,2,3,4] -> [24,12,8,6]
    // [1,2,6,24]
    // [24,24,12,4]
    // [24,12,8,6]

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] results = new int[n];
        int[] prefix = new int[n];
        int[] postfix = new int[n];

        int left = 1;
        for(int i = 0; i < n; i++) {
            left = left * nums[i];
            prefix[i] = left;
        }

        int right = 1;
        for(int j = n - 1; j >= 0; j--) {
            right = right * nums[j];
            postfix[j] = right;
        }

        for (int k = 0; k < n; k++) {
            if(k == 0) {
                results[k] = postfix[k + 1];
                continue;
            }
            if(k == n - 1) {
                results[k] = prefix[k - 1] * 1;
                continue;
            }

            results[k] = prefix[k - 1] * postfix[k + 1];
        }

        return results;
    }
}  
