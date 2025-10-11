package loops;

import java.util.Scanner;

/*
Given a natural number N, find all perfect numbers less than N. A natural number
is called perfect if it is equal to the sum of all its divisors except itself.
*/
public class PerfectNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        for (int i = 1; i <= number; i++) {
            int sum = 0;
            for (int j = 1; j < i; j++) {
                if (i % j == 0){
                    sum += j;
                }
            }
            if (sum == i){
                System.out.println(i);
            }
        }
    }
}
