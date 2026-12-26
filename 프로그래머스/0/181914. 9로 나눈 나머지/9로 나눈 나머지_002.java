class Solution {
    public int solution(String number) {
        char[] nums = number.toCharArray();
        int sum = 0;
        for (char ch : nums) {
            sum += Integer.valueOf(String.valueOf(ch));
        }
        return sum % 9;
    }
}