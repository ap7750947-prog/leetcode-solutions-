class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        StringBuilder word = new StringBuilder();
        int n = s.length();
        for(int i = 0; i < n; i++) {
            if(s.charAt(i) != ' ') {
                word.append(s.charAt(i));
            }
            else {
                sb.append(word.reverse());
                sb.append(' ');
                word = new StringBuilder();
            }
        }
        sb.append(word.reverse());
        return sb.toString();
    }
}