class Solution {
    public String solution(String my_string, String overwrite_string, int s) {
        StringBuilder sb = new StringBuilder();
        sb.append(my_string.substring(0, s));
        sb.append(overwrite_string);
        System.out.println(sb.length());
        System.out.println(sb);
        if (my_string.length() > overwrite_string.length() + s)
            sb.append(my_string.substring(sb.length()));
        
        return sb.toString();
    }
}