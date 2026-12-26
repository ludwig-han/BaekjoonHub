class Solution {
    public int solution(String number) {
        char[] nums = number.toCharArray();
        int sum = 0;
        for (char ch : nums) {
            sum += (int)ch - 48;
        }
        return sum % 9;
    }
}