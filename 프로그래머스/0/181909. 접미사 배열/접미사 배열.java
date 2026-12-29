import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    public String[] solution(String my_string) {
        ArrayList<String> arrList = new ArrayList<>();
        for (int i = 0; i < my_string.length(); i++) {
            arrList.add(my_string.substring(i));
        }
        
        String[] answer = new String[my_string.length()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = arrList.get(i);
        }
        Arrays.sort(answer);
        return answer;
    }
}