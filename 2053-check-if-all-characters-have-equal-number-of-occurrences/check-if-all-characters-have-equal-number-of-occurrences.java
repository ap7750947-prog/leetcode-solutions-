class Solution {
    public boolean areOccurrencesEqual(String s) {
        StringBuilder checked = new StringBuilder();
        int count = 0;
        int prev = -1;
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(checked.indexOf(String.valueOf(ch)) != -1) {
                continue;
            }
            checked.append(ch);
            count = 0;
            for(int j = 0; j < s.length(); j++) {
                if(s.charAt(j) == ch) {
                    count++;
                }
            }
            if(prev == -1) {
                prev = count;
            }
            else if(prev != count) {
                return false;
            }
        }
        return true;
    }
}