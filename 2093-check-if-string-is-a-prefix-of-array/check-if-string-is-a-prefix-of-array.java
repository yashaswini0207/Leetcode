class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder();
        for (String w : words) {
            ans.append(w);
            if (ans.length() == s.length())
                return ans.toString().equals(s);
            if (ans.length() > s.length())
                return false;
        }
        return false;
    }
}