import java.util.Scanner;
import java.lang.Math;

public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("******Select MENU******");
            System.out.println("Press 1 for Addition");
            System.out.println("Press 2 for Subtraction");
            System.out.println("Press 3 for Multiplication");
            System.out.println("Press 4 for Division");
            System.out.println("Press 5 for Sin");
            System.out.println("Press 6 for Cos");
            System.out.println("Press 7 for Tan");
            System.out.println("Press 8 for Inverse Sin");
            System.out.println("Press 9 for Inverse Cos");
            System.out.println("Press 10 for Inverse Tan");
            System.out.println("Press 11 for Quit Program");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            double num1, num2;

            switch (choice) {

                case 1:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    System.out.println("Result: " + (num1 + num2));
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    System.out.println("Result: " + (num1 - num2));
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();

                    System.out.println("Result: " + (num1 * num2));
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();

                    System.out.print("Enter second number (Please donot enter zero): ");
                    num2 = sc.nextDouble();

                    if (num2 != 0) {
                        System.out.println("Result: " + (num1 / num2));
                        System.out.println();
                    } else {
                        System.out.println("Error! Division by zero is not allowed.");
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();

                    System.out.println("Result: " + Math.sin(num1));
                    System.out.println();
                    break;

                case 6:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();

                    System.out.println("Result: " + Math.cos(num1));
                    System.out.println();
                    break;

                case 7:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();

                    System.out.println("Result: " + Math.tan(num1));
                    System.out.println();
                    break;

                case 8:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();

                    System.out.println("Result: " + Math.asin(num1));
                    System.out.println();
                    break;

                case 9:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();

                    System.out.println("Result: " + Math.acos(num1));
                    System.out.println();
                    break;

                case 10:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();

                    System.out.println("Result: " + Math.atan(num1));
                    System.out.println();
                    break;

                case 11:
                    System.out.println("Goodbye!");
                    System.out.println();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}