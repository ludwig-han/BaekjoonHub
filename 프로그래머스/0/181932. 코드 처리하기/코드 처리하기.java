class Solution {
    public String solution(String code) {
        StringBuilder ret = new StringBuilder();
        char mode = '0';
        
        for (int idx = 0; idx < code.length(); idx++) {
            char ch = code.charAt(idx);
            if (ch == '1') {
                mode = (mode == '0') ? '1' : '0';
                continue;
            }
            if (mode == '0' && idx % 2 == 0) {
                ret.append(ch);
            } else if (mode == '1' && idx % 2 != 0) {
                ret.append(ch);
            }
        }
        
        String answer = ret.toString();
        if (answer.length() == 0) return "EMPTY";
        else return answer;
    }
}