package loops;

import java.util.Scanner;
// Given a natural number N, find the number of odd digits in this number
public class OddDigitCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int counter = 0;
        int digit = scanner.nextInt();

        while (digit > 0){
            int tiny = digit % 10;
            if(tiny % 2 != 0){
                counter++;
            }
            digit = digit / 10;
        }
        System.out.println(counter);
    }
}
