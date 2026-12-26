class Solution {
    public int solution(int[] num_list) {
        int answer = 0;
        StringBuilder evenBuilder = new StringBuilder();
        StringBuilder oddBuilder = new StringBuilder();
        for (int num: num_list) {
            if (num % 2 == 0) {
                evenBuilder.append(num);
            } else {
                oddBuilder.append(num);
            }
        }
        answer = Integer.parseInt(evenBuilder.toString()) + Integer.parseInt(oddBuilder.toString());
        return answer;
    }
}