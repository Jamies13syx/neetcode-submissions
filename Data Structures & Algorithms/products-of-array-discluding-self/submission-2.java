class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        //        2    3    4    5
        //        1   1*2  1*2*3 1*2*3*4
        //postfix      1*5*4    1*5   *1
        arr[0] = 1;
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] * nums[i - 1];
        }
        int postfix = 1;
        for (int i = n - 1; i >= 0; i--) {
            arr[i] = arr[i] * postfix;
            postfix = postfix * nums[i];
        }
        return arr;
    }
}  
