class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[arr.length];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = arr[i];
        }
        
        for (int[] query : queries) {
            change(answer, query);
        }
        return answer;
    }
    
    public void change(int[] arr, int[] query) {
        int tmp = arr[query[0]];
        arr[query[0]] = arr[query[1]];
        arr[query[1]] = tmp;
    }
}