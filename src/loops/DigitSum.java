package loops;

import java.util.Scanner;
// Given a natural number N, find the sum of its digits.
public class DigitSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int digit = scanner.nextInt();

        while(digit > 0){
            int tiny = digit % 10;
            sum += tiny;
            digit = digit / 10;
        }
        System.out.println(sum);
    }
}
