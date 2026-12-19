class Solution {
    public boolean isPrefixString(String s, String[] words) {

        String str = "";

        for (String ch : words) {

            str += ch;

            if (str.length() > s.length()) {
                return false;
            }

            if (!s.startsWith(str)) {
                return false;
            }

            if (str.equals(s)) {
                return true;
            }
        }

        return false;
    }
}