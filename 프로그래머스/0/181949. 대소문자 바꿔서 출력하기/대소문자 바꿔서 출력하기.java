import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        for (int i = 0; i < a.length(); i++) {
            // 'a' - 'A' = 32
            char ch = a.charAt(i) >= 'a' ? (char)(a.charAt(i) - 32) : (char)(a.charAt(i) + 32);
            System.out.print(ch);
        }
    }
}