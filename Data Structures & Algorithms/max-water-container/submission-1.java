class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int left = 0;
        int right = n - 1;
        int res = 0;
        while (left < right) {
            int h = Math.min(heights[left], heights[right]);
            int w = right - left;
            res = Math.max(res, h * w);
            // 只有移动较短边，才有可能遇到更高的柱子来补偿宽度损失。
            if (heights[left] > heights[right]) {
                right--;
            }
            else {
                left++;
            }
        }
        return res;
    }
}
