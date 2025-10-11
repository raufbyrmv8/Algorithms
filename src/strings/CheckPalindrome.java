package strings;

import java.util.Scanner;

/*
Given a string, write a C++ program to determine whether it is a palindrome.
A palindrome is a word, number, phrase, or sequence of characters that reads the same backward as forward.
*/
public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        int left = 0;
        int right = text.length() - 1;

        boolean isPalindrome = true;
        while (left < right){
            isPalindrome = true;

            if (text.charAt(left)  != text.charAt(right)){
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        if (isPalindrome){
            System.out.print("True");
        }else {
            System.out.print("False");
        }
    }
}
