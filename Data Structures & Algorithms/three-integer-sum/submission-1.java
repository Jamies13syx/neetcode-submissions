class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        //-1 -1 -1 2
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            // first occurrence
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int target = -1 * nums[i];
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                if (nums[left] + nums[right] < target) {
                    left++;
                }
                else if (nums[left] + nums[right] > target) {
                    right--;
                }
                else {
                    res.add(List.of(nums[i], nums[left], nums[right]));
                    // fist occurrence counts, then move right
                    while (left < right && left < nums.length - 1 && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // first next different value for left
                    left++;
                    // fist occurrence counts, then move left
                    // while (left < right && right > 0 && nums[right] == nums[right - 1]) {
                    //     right--;
                    // }
                    //first next different value for right
                    right--;
                }
            }
        }
        return res;
    }
}
