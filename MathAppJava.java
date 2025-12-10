/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mathapp.java;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author Student
 */
public class MathAppJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in); {
    int choice;
    
    do { 
        System.out.println("\nCHOOSE A PROGRAM\n");
        System.out.println("1: Addition of two numbers");
        System.out.println("2: Subtraction of three numbers");
        System.out.println("3: Multiplication of two numbers");
        System.out.println("4: Division of two numbers");
        System.out.println("5: Factorial of an integer");
        System.out.println("6: Odds and evens numbers within an integer");
        System.out.println("7: Reverse of an Integer");
        System.out.println("8: Converting degrees to radian");
        System.out.println("9: Exit");
       
        choice = input.nextInt();

        switch (choice) {
            
    //Addition of two numbers        
        case 1 -> {
        System.out.println("\nPlease input your first addend");
        int x = input.nextInt();
        System.out.println("Please input your second addend");
        int y = input.nextInt();
        int z = x + y;
        System.out.println("The Sum is: " + z);
        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no)");
               }
            }
        }
        
    //Subtraction of three numbers    
        case 2 -> {
        System.out.println("\nPlease input your minuend.");
        int x = input.nextInt();
        System.out.println("Please input your first subtrahend.");
        int y = input.nextInt();
        System.out.println("Please input your second subtrahend.");
        int z = input.nextInt();
        int xyz = x - y - z;
        System.out.println("\nThe Overall Difference is: " + xyz);
        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no).");
                }
            }
        }
        
    //Multiplication of two numbers    
        case 3 -> {
        System.out.println("\nPlease input your multiplicand.");
        int x = input.nextInt();
        System.out.println("Please input your multiplier.");
        int y = input.nextInt();
        int z = x * y;
        System.out.println("\nThe Product is: " + z);
        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no)");
                }
            }
        }
        
    //Division of two numbers    
        case 4 -> {
        System.out.println("\nPlease input your dividend.");
        int x = input.nextInt();
        System.out.println("Please input your divisor.");
        int y = input.nextInt();
        int z = x / y;
        System.out.println("\nThe Quotient is: " + z);
        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
         break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no)");
                }
            }
        }
        
    //Factorial of an integer    
        case 5 -> {
        System.out.println("\nPlease input a positive Integer.");
        boolean validInput = false;
        int x = input.nextInt();
        int factorial = 1;

        do {                           
        if (x >= 0) {

        validInput = true;

        } else {
        System.out.println("\nPlease input your Integer again.");
        }

        for (int i = 1; i <= x; i++) {
        factorial = factorial * i;
        }
        System.out.println("Factorial: " + factorial);

        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no)");
                }
            }

        }while (!validInput);
        }
        
    //Odds and evens numbers within an integer                
        case 6 -> {
        System.out.println("\nPlease input an Integer.");
        int Integer = input.nextInt();

        System.out.println("\nEven numbers: ");
        for (int i = 0; i <= Integer; i += 2) {
        System.out.println(i);
        }
        System.out.println("Odd numbers: ");
        for (int i = 1; i <= Integer; i += 2) {
        System.out.println(i);
        }
        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no)");
                }
            }
        }
        
    //Reverse of an integer    
        case 7 -> {
        int Numberreversi = 0;
        System.out.println("\nPlease input an Integer");
        int Integer = input.nextInt();

        System.out.println("\nReversed of the Integer: ");
        for (int i = Integer; i != 0; i /= 10) {
        int digit = i % 10;
        Numberreversi = Numberreversi * 10 + digit;
        }
        System.out.println(Numberreversi);

        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no)");
               }
            }
        }  
        
    //Converting degrees to radian    
        case 8 -> {
        System.out.println("\nEnter angle in Degrees: ");
        double deg = input.nextDouble();
        double rad = toRadians(deg);

        System.out.println("\nChoose a function");
        System.out.println("1: Sine\n2: Cosine\n3: Tangent\n4: All");
        int ch = input.nextInt();

        if (ch == 1 || ch == 4) {
        System.out.printf("\nsin(%.2f deg) = %.4f%n", deg, sin(rad));
        }
        if (ch == 2 || ch == 4) {
        System.out.printf("cos(%.2f deg) = %.4f%n", deg, cos(rad));
        }
        if (ch == 3 || ch == 4) {
        if (abs(cos(rad)) < 1e-10) {
         System.out.println("tan unidentified at this angle.");
        } else {
        System.out.printf("tan(%.2f deg) = %.4f%n", deg, tan(rad));
            }
        }
        String A = input.nextLine();
        boolean continueProgram = true;
        while (continueProgram) {
        System.out.println("\nDo you want to run another computation?\n(yes or no?)");
        A = input.nextLine();

        if (A.equals("yes")) {
        System.out.println("\nContinuing program...");
        continueProgram = true;
        break;

        } else if (A.equals("no")) {
        System.out.println("\nExiting the program.");
        continueProgram = false;
        System.exit(0);

        } else {
        System.out.println("\nInvalid input. Please enter (yes or no?)");
                }
            }
        }
        
    //Exiting the program    
        case 9 -> {
        System.out.println("\nThank You And Goodbye.");
        System.exit(0);
        }
        default ->
        System.out.println("\nInvalid Choice");
            }

        } while (choice != 0);
        }
    }
}
