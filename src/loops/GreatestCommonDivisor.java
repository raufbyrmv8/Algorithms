package loops;

import java.util.Scanner;

// Given two natural numbers A and B, find their greatest common divisor (GCD).
public class GreatestCommonDivisor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        int max = 0;
        for (int i = 1; i <= firstNumber; i++) {
            for (int j = 1; j <= secondNumber ; j++) {
                if (firstNumber % i == secondNumber % j){
                    if (i > max && i == j){
                        max = i;
                    }
                }
            }
        }
        System.out.println(max);
    }
}
