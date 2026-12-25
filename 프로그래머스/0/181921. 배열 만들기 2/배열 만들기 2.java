import java.util.ArrayList;
class Solution {
    public int[] solution(int l, int r) {
        ArrayList<Integer> _answer = new ArrayList();
        for (int i = l; i <= r; i++) {
            char[] arr = String.valueOf(i).toCharArray();
            int idx;
            for (idx = 0; idx < arr.length; idx++) {
                if (arr[idx] != '5' && arr[idx] != '0')
                    break;
            }
            if (idx == arr.length)
                _answer.add(i);
        }
        
        if (_answer.size() < 1)
            return new int[]{-1};
        int answer[] = new int[_answer.size()];
        for (int j = 0; j < _answer.size(); j++)
            answer[j] = _answer.get(j);
        
        return answer;
        
        
//         // l 치환
//         int digit = 0;      // l의 자리 수 - 1
//         while (l / (int)Math.pow(10, digit) != 0)
//             digit++;
        
//         int transL;
//         int i;
//         for (i = digit; i >= 0; i--) {
//             if (l / (int)Math.pow(10, i) > 5) {
//                 transL = (int)Math.pow(10, digit + 1);
//                 break;
//             } else {
//                 if (l / (int)Math.pow(10, i) < 10)
//                     l = 5*(int)Math.pow(10, digit) + l % (int)Math.pow(10, i);
//                 else l = l - l % (int)Math.pow(10, i);
//             }
//         }
//         if (i < 0) transL = l;
        
//         // r 치환
//         int transR;
        
        
//         // l과 r 사이의 요소 계산
    }
}