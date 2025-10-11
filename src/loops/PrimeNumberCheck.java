package loops;

import java.util.Scanner;

// Given a natural number N, determine if it is a prime number.
public class PrimeNumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();

        boolean isMarker = true;

        for (int i = 2; i < digit; i++) {
            isMarker = true;
            if (digit % i == 0){
                isMarker = false;
                break;
            }
        }

        if (isMarker){
            System.out.println("Yes");
        }else {
            System.out.println("No");
        }
    }
}
