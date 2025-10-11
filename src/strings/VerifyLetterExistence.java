package strings;

import java.util.Scanner;

/*
Given two strings, write a C++ program to determine whether all the letters in the second string appear in the first string.
Return true if they do, otherwise return false.
*/
public class VerifyLetterExistence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        String secondText = scanner.nextLine();
        boolean isFound = true;
        for (int i = 0; i < secondText.length(); i++) {
            boolean found = false;
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)){
                    found = true;
                    break;
                }
            }
            if (!found){
                isFound = false;
                break;
            }
        }
        if (isFound){
            System.out.print("true");
        }else {
            System.out.print("false");
        }
    }
}
