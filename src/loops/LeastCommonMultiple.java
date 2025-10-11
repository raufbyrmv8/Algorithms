package loops;

import java.util.Scanner;

// Given two natural numbers A and B, find their least common multiple (LCM).
public class LeastCommonMultiple {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstDigit = scanner.nextInt();
        int secondDigit = scanner.nextInt();

        int gcd = 0;
        for (int i = 1; i <= firstDigit; i++) {

            for (int j = 1; j <= secondDigit; j++) {
                if (firstDigit % i == 0 && secondDigit % j == 0){
                    if (i == j && i > gcd){
                        gcd = i;
                    }
                }
            }
        }
        int lcm = (firstDigit * secondDigit) / gcd;
        System.out.println(lcm);
    }
}
