class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            String key = helper(str);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        for (List<String> list : map.values()) {
            res.add(list);
        }
        return res;
    }
    // identifier generation
    String helper(String str) {
        char[] strArr = str.toCharArray();
        Arrays.sort(strArr);
        return new String(strArr);
    }
}
