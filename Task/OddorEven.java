import java.util.Scanner;

public class OddorEven {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    
    System.out.print("Enter a number to check : ");
    int number = scan.nextInt();
    scan.close();

    String message = (number % 2 == 0) ? number + " an even": number + " an odd";
    
    System.out.println(message);
    }
}
