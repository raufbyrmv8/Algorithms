package strings;

import java.util.Scanner;

/*
Given a string, write a C++ program to count the number of vowels (a, e, i, o, u) in the string and print the count.
*/
public class CountVowelsInAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        int counter = 0;

        for (int i = 0; i < text.length(); i++) {
            int c = text.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                counter++;
            }
        }
        System.out.print("number of vowels -> " + counter);
    }
}
