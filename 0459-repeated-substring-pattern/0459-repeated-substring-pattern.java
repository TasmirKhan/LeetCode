class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String s2 = s.substring(1, s.length()) + s.substring(0, s.length()-1);
        return s2.contains(s);
    }
}