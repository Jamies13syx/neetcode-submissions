class Solution {
    public boolean isAnagram(String s, String t) {
        int[] count = new int[26];
        for (char c1 : s.toCharArray()) {
            count[c1 - 'a']++;
        }
        for (char c2 : t.toCharArray()) {
            count[c2 - 'a']--;
        }
        for (int num : count) {
            if (num != 0) {
                return false;
            }
        }
        return true;
    }
}
