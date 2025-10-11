package strings;

import java.util.Scanner;

/*
Given a string containing words separated by spaces, write a C++ program to find and output the largest word in the string.
The largest word is the one with the most characters. If there are multiple words with the same maximum length, output the first one encountered.
*/
public class LargestWordInAString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        String longestWord = "";
        for (int i = 0; i < text.length(); i++) {
            String word = "";
            while (Character.isLetter(text.charAt(i))){
                word += text.charAt(i);
                i++;
            }
            if (word.length() > longestWord.length()){
                longestWord = word;
            }
        }

        System.out.print(longestWord);
    }
}
