package loops;

import java.util.Scanner;
// Given a natural number N, find the maximum digit present in this number.
public class MaximumDigitFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        int max_number = 0;

        while (digit > 0){
            int tiny = digit % 10;
            if (tiny > max_number){
                max_number = tiny;
            }
            digit = digit / 10;
        }

        System.out.println(max_number);
    }
}
