package loops;

import java.util.Scanner;

/*
Given two natural numbers M and N,
find all pairs of friendly numbers between M and N (M < N < 10000).
Two natural numbers A and B are called friendly if each of them is equal to the sum of divisors of the other,
except for the number itself.
*/
public class FriendlyNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstDigit = scanner.nextInt();
        int secondDigit = scanner.nextInt();

        for (int i = firstDigit; i <= secondDigit ; i++) { // 200, 300
            int sumOfFirstDigit = 0;
            for (int j = 1; j < i; j++) {
                if (i % j == 0){
                    sumOfFirstDigit += j; // 284
                }
            }
            if (sumOfFirstDigit > i && sumOfFirstDigit <= secondDigit){
                int sumOfSecondDigit = 0;
                for (int k = 1; k < sumOfFirstDigit; k++) {
                    if (sumOfFirstDigit % k == 0){
                        sumOfSecondDigit += k;
                    }
                }
                if (sumOfSecondDigit == i){
                    System.out.println(i + ", " + sumOfFirstDigit);
                }
            }

        }

    }
}
