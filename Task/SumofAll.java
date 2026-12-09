import java.util.Scanner;
public class SumofAll {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter number for num1 : ");
        int num1 = scan.nextInt();
        System.out.print("Enter number for num2 : ");
        int num2 = scan.nextInt();
        System.out.print("Enter number for num3 : ");
        int num3 = scan.nextInt();
        System.out.print("Enter number for num4 : ");
        int num4 = scan.nextInt();
        System.out.print("Enter number for num5 : ");
        int num5 = scan.nextInt();
        scan.close();

        int sum = 0;
        sum += num1 + num2 + num3 + num4 + num5;
        System.out.println("Sum of all entered number is : " + sum);

    }
}
