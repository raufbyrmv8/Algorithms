package strings;

import java.util.Scanner;

/*
Write a C++ program that takes a string as input and shifts every letter in the string to the next letter in the alphabet while preserving the case
(uppercase remains uppercase, and lowercase remains lowercase). Non-alphabetic characters should remain unchanged.
*/
public class ShiftLettersInAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        StringBuilder sb = new StringBuilder(text.length());

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                c = (char) ('a' + (c - 'a' + 1) % 26);
            } else if (c >= 'A' && c <= 'Z') {
                c = (char) ('A' + (c - 'A' + 1) % 26);
            }
            sb.append(c);
        }

        System.out.println(sb.toString());
    }
}
