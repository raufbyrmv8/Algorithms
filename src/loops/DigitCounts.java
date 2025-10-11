package loops;

import java.util.Scanner;
// Given a natural number N, count the number of digits in that number.
public class DigitCounts {
    public static void main(String[] args) {
        int counter = 0;
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        while(number > 0){
            number = number / 10;
            counter++;
        }

        System.out.println(counter);
    }
}
