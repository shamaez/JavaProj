import Package.MyClass;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        //Create Scanner class to accept user input
        Scanner input = new Scanner(System.in);
        //Declare and initialize choice for the loop
        int choice = -1;

        //While loop to execute repeatedly until 0 is chosen.
        while (choice != 0) {
            //Display output for MENU OPTIONS
            System.out.println("---------------------------");
            System.out.println("       MENU OPTIONS");
            System.out.println("---------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.println();

        //Initialize try-catch block to ONLY accept numbers as input
        try {
            System.out.print("Enter your Choice: ");
            choice = input.nextInt();

            //Switch block for choosing an activity
            switch (choice){
                case 1: {
                    System.out.print("Enter Celsius: ");
                    double c = input.nextDouble();
                    System.out.println(c + "°C = " + MyClass.celsiusToFahrenheit(c) + "°F");
                    break;
                }
                case 2:{
                    System.out.print("Enter a Number: ");
                    int n = input.nextInt();
                    System.out.println(MyClass.isEven(n));
                    break;
                }
                case 3:{
                    System.out.print("Enter Inch: ");
                    int n = input.nextInt();
                    System.out.println(n + " inches = " + MyClass.inchToCm(n) + " centimeters");
                    break;
                }
                case 4:
                {
                    System.out.print("Enter length: ");
                    int l = input.nextInt();
                    System.out.print("Enter width: ");
                    int w = input.nextInt();
                    System.out.println("The area of rectangle is " + MyClass.areaR(l,w));
                    break;
                }
                case 5:{
                    System.out.print("Enter start: ");
                    int s = input.nextInt();
                    System.out.print("Enter end: ");
                    int e = input.nextInt();
                    System.out.println("The sum of the numbers between " + s +  " and " + e + " is " + MyClass.addRangeOfNumbers(s, e));
                    break;
                }
                case 0: {
                    System.out.println("Goodbye!");
                    break;
                }
                default:
                    System.out.println("Input numbers between 0 - 5 only.");
            }

            } catch (InputMismatchException err) {
                 System.out.println("Please input numbers only.");
                 input.next();
                 choice = -1;
            }
        }
    }
}
