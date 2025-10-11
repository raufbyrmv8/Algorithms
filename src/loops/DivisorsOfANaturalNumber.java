package loops;

import java.util.Scanner;

// Given a natural number N, find all its divisors.
public class DivisorsOfANaturalNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();

        for (int i = 1; i <= digit; i++) {
            if (digit % i == 0){
                System.out.println(i);
            }
        }
    }
}
