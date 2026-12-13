class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // case: odd
        if (n % 2 == 1) {
            for (int i = 1; i <= n; i+=2)
                answer += i;
        }
        // case: even
        else {
            for (int i = 2; i <= n; i+=2)
                answer += i * i;
        }
        
        return answer;
    }
}