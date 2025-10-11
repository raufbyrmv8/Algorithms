package strings;
import java.util.Scanner;

/*
You are given two strings as input.
Your task is to find the longest substring that is common to all of the given strings.
This problem has applications in DNA sequence alignment and plagiarism detection.
*/
public class LongestCommonSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        String secondText = scanner.nextLine();


        String longestWord = "";

        for (int i = 0; i < text.length(); i++) {

            String word = "";

            for (int j = 0; j < secondText.length(); j++) {
                while (i< j && text.charAt(i) == secondText.charAt(j)){
                    word += text.charAt(i);
                    i++;
                }
            }

            if (longestWord.length() < word.length()){
                longestWord = word;
            }
        }
        System.out.print("Longest Common Substring: " + longestWord);
    }
}
