package strings;

import java.util.Scanner;

/*
Given a string containing alphabetic characters,
write a C++ program to sort and output the characters in the string in ascending order.
Exclude numbers and punctuation symbols from sorting.
*/
public class SortCharactersInAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        StringBuilder onlyLetters = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                onlyLetters.append(Character.toLowerCase(c));
            }
        }
        char[] a = onlyLetters.toString().toCharArray();
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    char tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }
        }
        System.out.println(new String(a));
    }
}
