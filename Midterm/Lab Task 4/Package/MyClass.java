package Package;

public class MyClass {

    //Problem 1. Temperature Converter
    public static double celsiusToFahrenheit(double c) {
        return ((c * 1.8) + 32);
    }

    // Problem 2. Even Number Checker
    public static int isEven(int n) {
        if (n % 2 == 0) {
            System.out.println("Even!");
        } else {
            System.out.print("Odd!");
        }
        return n;
    }

    //Problem 3. Inches To Cm Converter
    public static double inchToCm(double n) {
        n *= 2.4;
        return n;
    }

    //Problem 4. Area of a Rectangle Converter
    public static int areaR(int l, int w) {
        return l * w;
    }

    //Problem 5. Recursive Task
    public static int addRangeOfNumbers(int s, int e) {
        //base case
        if (s > e){
            return 0;
        }
        //recursive case
        else {
            return s + addRangeOfNumbers(s + 1, e);
        }
    }
}
