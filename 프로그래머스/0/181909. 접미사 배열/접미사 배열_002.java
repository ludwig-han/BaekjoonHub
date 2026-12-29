import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public String[] solution(String my_string) {
        ArrayList<String> arrList = new ArrayList<>();
        for (int i = 0; i < my_string.length(); i++) {
            arrList.add(my_string.substring(i));
        }
        arrList.sort(Comparator.naturalOrder());
        
        String[] answer = new String[my_string.length()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = arrList.get(i);
        }
        
        return answer;
    }
}