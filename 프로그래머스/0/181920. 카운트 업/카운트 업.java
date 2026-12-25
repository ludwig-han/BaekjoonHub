import java.util.ArrayList;
class Solution {
    public int[] solution(int start_num, int end_num) {
        
        ArrayList<Integer> _ans = new ArrayList();
        for (int i = start_num; i <= end_num; i++) {
            _ans.add(i);
        }
        
        int[] answer = new int[_ans.size()];
        for (int i = 0; i < _ans.size(); i++)
            answer[i] = _ans.get(i);
        return answer;
    }
}