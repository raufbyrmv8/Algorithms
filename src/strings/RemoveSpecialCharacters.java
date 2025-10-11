package strings;

import java.util.Scanner;

/*
Given a string containing alphanumeric characters and special characters, write a C++ program to remove all the special characters from the string.
*/
public class RemoveSpecialCharacters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        for (int i = 0; i < text.length(); i++) {
            int c = text.charAt(i);
            if (Character.isLetter(c) || text.charAt(i) == ' '){
                System.out.print(text.charAt(i));
            }
        }
    }
}
