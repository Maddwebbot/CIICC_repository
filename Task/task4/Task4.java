package task4;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a word that can be reversed: ");
        StringBuilder word = new StringBuilder(scan.nextLine());

        StringBuilder reversedword = new StringBuilder(word);
        reversedword.reverse();

        System.out.println("\nWord: " + word);
        System.out.println("Reversed word: " + reversedword);

        if (word.toString().equals(reversedword.toString())) {
            System.out.println("The input string is a palindrome.");
        } else {
            System.out.println("Not a palindrome.");
        }

        scan.close();
    }
}
