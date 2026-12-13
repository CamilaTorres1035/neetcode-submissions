class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] output = new int[n];

        int pre = 1;
        for (int i = 0; i < n; i++){
            output[i] = pre;
            pre *= nums[i];
        }

        int suf = 1;
        for (int i = n-1; i >= 0; i--){
            output[i] *= suf;
            suf *= nums[i];
        }

        return output;
    }
}  
