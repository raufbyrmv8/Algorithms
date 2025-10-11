package loops;

import java.util.Scanner;

// Given two natural numbers N1 and N2, find all prime numbers between N1 and N2 (inclusive).
public class PrimeNumbersBetweenN1AndN2 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();

        for (int i = firstNumber; i < secondNumber; i++) {
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0){
                    isPrime = false;
                    break;
                }
            }
            if (isPrime){
                System.out.println(i);
            }
        }


    }
}
