import java.util.ArrayList;

class Solution {
    public int[] solution(String[] intStrs, int k, int s, int l) {
        ArrayList<Integer> _answer = new ArrayList<>();
        for (String numStr : intStrs) {
            char[] numArr = numStr.toCharArray();
            StringBuilder sb = new StringBuilder();
            for (int idx = s; idx < s + l; idx++) {
                sb.append(numArr[idx]);
            }
            int num = Integer.parseInt(sb.toString());
            if (num > k) _answer.add(num);
            sb.setLength(0);
        }
        
        int[] answer = new int[_answer.size()];
        for (int i = 0; i < answer.length; i++)
            answer[i] = _answer.get(i);
        
        return answer;
    }
}