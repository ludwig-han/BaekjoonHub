class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[queries.length];
        int idx = 0;
        for (int[] query: queries) {
            int min = 1000001;
            
            for (int i = query[0]; i <= query[1]; i++) {
                if (query[2] < arr[i] && min > arr[i] ) {
                    min = arr[i];
                }
            }
            if (min == 1000001) min = -1;
            answer[idx++] = min;
        }
        return answer;
    }
}