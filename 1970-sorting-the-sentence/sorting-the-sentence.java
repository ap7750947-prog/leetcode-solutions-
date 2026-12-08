class Solution {
    public String sortSentence(String s) {
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= words.length; i++) {
            for(int j = 0; j < words.length; j++) {
                String word = words[j];
                int num = word.charAt(word.length() - 1) - '0';
                if(num == i) {
                    sb.append(word.substring(0, word.length() - 1));
                    sb.append(" ");
                }
            }
        }
        return sb.toString().trim();
    }
}