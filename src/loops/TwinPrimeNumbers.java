package loops;

import java.util.Scanner;

public class TwinPrimeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int digit = scanner.nextInt();

        for (int i = 2; i <= digit - 2; i++) {
            boolean isFound = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0){
                    isFound = false;
                    break;
                }
            }

            for (int j = 2; j * j <= i+2; j++) {
                if ((i+2) % j == 0){
                    isFound = false;
                    break;
                }
            }
            if (isFound && i != 2){
                System.out.println("("+i + ", " + (i + 2)+")");
            }
        }
    }
}
