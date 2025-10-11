package strings;

import java.util.Scanner;

/*
Write a function that takes a string as input and compresses it by replacing consecutive repeated characters with the character followed by the count of its repetitions.
For example, "aaabbbcc" would become "a3b3c2."
*/
public class StringCompression {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        int counter = 0;
        char curr = text.charAt(0);
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == curr){
                counter++;
            }else {
                System.out.print(curr + "" + counter);
                curr = text.charAt(i);
                counter = 0;
            }
        }
        System.out.println(curr + "" + counter);
    }
}
