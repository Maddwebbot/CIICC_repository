package Task.task7;

import java.util.Scanner;

public class Task7 implements ArithmeticOps {

    public double addition(double x, double y) {
        return x + y;
    }

    public double subtraction(double x, double y) {
        return x - y;
    }

    public double multiplication(double x, double y) {
        return x * y;
    }

    public double division(double x, double y) {
        return x / y;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Task7 ops = new Task7();

        System.out.print("Enter num1: ");
        double num1 = scan.nextDouble();

        System.out.print("Enter num2: ");
        double num2 = scan.nextDouble();

        System.out.println("Addition: " + ops.addition(num1, num2));
        System.out.println("Subtraction: " + ops.subtraction(num1, num2));
        System.out.println("Multiplication: " + ops.multiplication(num1, num2));
        System.out.println("Division: " + ops.division(num1, num2));

        scan.close();
    }
}

interface ArithmeticOps {
    double addition(double x, double y);
    double subtraction(double x, double y);
    double multiplication(double x, double y);
    double division(double x, double y);
}