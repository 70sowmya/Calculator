package task1;

import java.util.Scanner;

public class Calculator
{
    static double add(double n1, double n2)
    {
        return n1+n2;
    }
    static double sub(double n1, double n2)
    {
        return n1-n2;
    }
    static double mul(double n1, double n2)
    {
        return n1*n2;
    }
    static double div(double n1, double n2) 
    {
        if (n2==0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return n1/n2;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("---Calculator Menu---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            if (choice == 5) {
                System.out.println("Exiting Calculator... Thank You!");
                break;
            }
            System.out.print("Enter First Number: ");
            double n1 = sc.nextDouble();
            System.out.print("Enter Second Number: ");
            double n2 = sc.nextDouble();
            try {
                double result;
                switch (choice) {
                    case 1:
                        result=add(n1,n2);
                        break;
                    case 2:
                        result=sub(n1,n2);
                        break;
                    case 3:
                        result=mul(n1,n2);
                        break;
                    case 4:
                        result=div(n1,n2);
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        continue;
                }
                System.out.println("Result: " + result);
            } 
            catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while(true);
    }
}
