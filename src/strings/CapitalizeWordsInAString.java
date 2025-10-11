package strings;

import javax.xml.stream.events.Characters;
import java.util.Scanner;

/*
Given a string containing words separated by spaces,
write a C++ program to capitalize the first letter of each word while converting the rest of each word to lowercase.
Words are separated by a single space.
*/
public class CapitalizeWordsInAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (i == 0 || text.charAt(i - 1) == ' ' || !Character.isLetterOrDigit(text.charAt(i - 1))){
                System.out.print(Character.toUpperCase(c));
            }else {
                System.out.print(Character.toLowerCase(c));
            }

        }
    }
}
