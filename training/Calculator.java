package training;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        int a, b;

        do {

            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Enter first number: ");
                    a = sc.nextInt();

                    System.out.print("Enter second number: ");
                    b = sc.nextInt();

                    System.out.println("Result = " + (a + b));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    a = sc.nextInt();

                    System.out.print("Enter second number: ");
                    b = sc.nextInt();

                    System.out.println("Result = " + (a - b));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    a = sc.nextInt();

                    System.out.print("Enter second number: ");
                    b = sc.nextInt();

                    System.out.println("Result = " + (a * b));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    a = sc.nextInt();

                    System.out.print("Enter second number: ");
                    b = sc.nextInt();

                    System.out.println("Result = " + (a / b));
                    break;

                case 5:
                    System.out.println("Exiting Calculator...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 5);

        sc.close();
    }
}