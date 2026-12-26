class Solution {
    public String solution(String my_string, int[][] queries) {
        StringBuilder builder = new StringBuilder();
        char[] arr = my_string.toCharArray();
        
        for (int[] query: queries) {
            for (int i = 0; i < query[0]; i++) {
                builder.append(arr[i]);
            }
            for (int i = query[0]; i <= query[1]; i++) {
                builder.append(arr[query[1] + query[0] - i]);
            }
            for (int i = query[1] + 1; i < arr.length; i++) {
                builder.append(arr[i]);
            }
            arr = builder.toString().toCharArray();
            builder = new StringBuilder();
        }
        return new String(arr);
    }
}