package task5;
import  java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter a number one: ");
        int num1 = scan.nextInt();

        System.out.print("Enter a number two: ");
        int num2 = scan.nextInt();

        System.out.print("Enter a number three: ");
        int num3 = scan.nextInt();

        if(num1 == num2 && num1 == num3){
            System.out.println("All nummbers are equal");
        }else if(num1 >= num2 && num1 >= num3){
            System.out.println("Num 1 is the largest");
        }else if(num2 >= num1 && num2 >= num3){
            System.out.println("Num 2 is the largest");
        }else{
            System.out.println("Num 3 is the largest");
        }
        
        scan.close();
    }

    
}
