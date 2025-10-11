package loops;

import java.util.Scanner;
// Given a natural number N, determine if it is a power of 2.
public class PowerOfTwoCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        while (number % 2 == 0){
            number = number / 2;
        }
        if(number == 1){
            System.out.println("Yes");
        }else {
            System.out.println("No");
        }
    }
}
