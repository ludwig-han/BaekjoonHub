import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        StringBuilder sb = new StringBuilder();
        for (char ch : a.toCharArray()) {
            sb.append(ch);
            sb.append('\n');
        }
        System.out.println(sb);
    }
}