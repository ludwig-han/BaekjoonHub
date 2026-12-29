class Solution {
    public String solution(String[] my_strings, int[][] parts) {
        StringBuilder builder = new StringBuilder();
        for (int j = 0; j < my_strings.length; j++) {
            for (int i = parts[j][0]; i <= parts[j][1]; i++) {
                builder.append(my_strings[j].charAt(i));
            }
        }
        
        return builder.toString();
    }
}