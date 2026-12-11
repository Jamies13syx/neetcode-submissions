class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        for (int i = 0; i < nums.length; i++) {
            int candidate = target - nums[i];
            if (map.containsKey(candidate)) {
                List<Integer> list = map.get(candidate);
                //[1,3,4,2] target == 6, bad result [1, 1]
                int candidateIndex = list.get(list.size() - 1);
                if (i != candidateIndex) {
                    return new int[] {i, list.get(list.size() - 1)};
                }
            }
        }
        return new int[] {-1, -1};
    }
}
