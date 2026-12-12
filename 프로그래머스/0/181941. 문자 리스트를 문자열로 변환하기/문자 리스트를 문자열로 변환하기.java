class Solution {
    public String solution(String[] arr) {
        StringBuilder sb = new StringBuilder();
        // for (char ch : arr.toCharArray())
        //     sb.append(ch);
        // forEach (char ch : arr)
        //     sb.append(ch);
        //for (int i = 0; i < arr.length(); i++)
        for (int i = 0; i < arr.length; i++)
            sb.append(arr[i]);
        return sb.toString();
    }
}