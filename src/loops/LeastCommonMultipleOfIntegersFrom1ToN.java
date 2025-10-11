package loops;

import java.util.Scanner;

// Given a natural number N, find the least common multiple (LCM) of all integers from 1 to N.
public class LeastCommonMultipleOfIntegersFrom1ToN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();
        int lcm = 1;

        for (int i = 2; i <= digit ; i++) {
            int temp = lcm;

            while (temp % i != 0){
                temp += lcm;
            }

            lcm = temp;
        }

        System.out.println(lcm);
    }
}
