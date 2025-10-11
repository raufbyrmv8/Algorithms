package loops;

import java.util.Scanner;
// Given a natural number N, determine if it is a palindrome (reads the same forwards and backwards).
public class PalindromeNumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        int palindrome = 0;
        int original_number = digit;

        while (digit > 0){
            int tiny = digit % 10;
            palindrome = (palindrome * 10) + tiny;
            digit = digit / 10;
        }

        if (palindrome == original_number){
            System.out.println("YES");
        }else {
            System.out.println("NO");
        }
    }
}
