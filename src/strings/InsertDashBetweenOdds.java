package strings;

import java.util.Scanner;

/*
Given a string of numbers, write a C++ program to insert a dash character ('-') between two distinct odd numbers in the string.
*/
public class InsertDashBetweenOdds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        String word = "";
        for (int i = 0; i < text.length(); i++) {
            word += text.charAt(i);
            if (i + 1 < text.length() && text.charAt(i) % 2 != 0 && text.charAt(i + 1) % 2 != 0 && text.charAt(i) != text.charAt(i + 1)){
                word += '-';
            }
        }
        System.out.print(word);
    }
}
