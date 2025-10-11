package loops;

import java.util.Scanner;
// Given a natural number N, find out how many times its maximum digit occurs in this number.
public class MaximumDigitOccurrence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        int max_digit = 0;
        int counter = 0;

        while (digit > 0){
            int tiny = digit % 10;
            if (tiny > max_digit){
                max_digit = tiny;
                counter = 1;
            } else if (tiny == max_digit) {
                counter++;
            }
            digit = digit / 10;
        }
        System.out.println(counter);
    }
}
