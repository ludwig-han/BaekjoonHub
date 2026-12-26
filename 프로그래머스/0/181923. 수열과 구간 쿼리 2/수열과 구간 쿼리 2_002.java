import java.util.ArrayList;
class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int[] query: queries) {
            int _k = 1000001;
            for (int i = query[0]; i <= query[1]; i++) {
                if (query[2] < arr[i] && arr[i] < _k)
                    _k = arr[i];
            }
            if (_k == 1000001)
                _k = -1;
            list.add(_k);
        }
        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++)
            answer[i] = list.get(i);
        return answer;
    }
}