import java.util.ArrayList;
class Solution {
    public int[] solution(int[] arr) {
        ArrayList<Integer> _stk = new ArrayList<>();
        for(int i = 0; i < arr.length;) {
            if (_stk.size() == 0) {
                _stk.add(arr[i++]);
                continue;
            }
            if (_stk.get(_stk.size() - 1) < arr[i]) {
                _stk.add(arr[i++]);
                continue;
            } else {
                _stk.remove(_stk.size() - 1);
            }
        }
        
        
        
        int[] stk = new int[_stk.size()];
        for (int i = 0; i < _stk.size(); i++)
            stk[i] = _stk.get(i);
        return stk;
    }
}