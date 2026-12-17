class Solution {
    public int[] solution(int[] num_list) {
        int[] answer = new int[num_list.length + 1];
        
        for (int i = 0; i < num_list.length; i++) {
            answer[i] = num_list[i];
        }
        
        int lastIdx = answer.length - 1;
        if (answer[lastIdx - 2] < answer[lastIdx - 1]) {
            answer[lastIdx] = answer[lastIdx - 1] - answer[lastIdx - 2];
        } else {
            answer[lastIdx] = answer[lastIdx - 1] * 2;
        }
        return answer;
    }
}