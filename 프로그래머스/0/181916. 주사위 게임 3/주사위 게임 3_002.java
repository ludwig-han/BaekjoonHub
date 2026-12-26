import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(int a, int b, int c, int d) {
        
        int answer = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int n: new int[]{a, b, c, d}) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        
        switch (map.size()) {
            case 4:
                int least = 7;
                for (int num: map.keySet()) {
                    if (num < least)
                        least = num;
                }
                answer = least;
                break;
            case 3:                     // ex) 1 1 2 3
                answer = 1;
                
                for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
                    int key = entry.getKey();
                    int value = entry.getValue();
                    if (value == 1)
                        answer *= key;
                }
                break;
            case 2:
                if (map.containsValue(3)) {     // ex) 1 1 1 6
                    int p = 0;
                    int q = 0;
                    for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
                        int count = entry.getValue();
                        if (count == 3)
                            p = entry.getKey();
                        else if (count == 1)
                            q = entry.getKey();
                    }
                    answer = (int)Math.pow(10 * p + q, 2);
                } else {                        // ex) 1 1 6 6
                    int sum = 0;
                    int sub = 0;
                    for (int key: map.keySet()) {
                        sum += key;
                        sub += key;
                        sub *= -1;
                    }
                    answer = sum * (int)Math.abs(sub);
                }
                break;
            case 1:     // 6 6 6 6
                int p = 0;
                for (int key: map.keySet())
                    p = key;
                answer = 1111 * p;
        }
        
        return answer;
    }
}