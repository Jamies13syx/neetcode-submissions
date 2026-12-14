class Solution {

    public String encode(List<String> strs) {
        if (strs.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length());
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        if (str.length() == 0) {
            return res;
        }
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            // now index of j goes to #
            int length = Integer.parseInt(str.substring(i, j));
            //
            i = j + 1;
            res.add(str.substring(i, i + length));
            i = i + length;
        }
        return res;
    }
}
