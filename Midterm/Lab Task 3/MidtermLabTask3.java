import java.util.Scanner;

public class StudentsGradesMan {
    public static double getAverage(double n1, double n2, double n3) {
        return (n1 + n2 + n3)/3;
    }
    // Method 1: Determine if the student's average passed or failed
    public static String getRemarks(double ave) {
        if (ave >= 60){ 
            return "PASSED"; 
        } else  {
           return "FAILED";
        }
    }
    // Method 2: Store student's informations
    public static void studInfo(String studNo, String studName, String course, String yearL) {
        System.out.println("------------------------------");
        System.out.println("Student Details: " + studNo + " " + course + " " + yearL);
        System.out.println("Full Name: " + studName);
    }
    //Method 3: Let the student chose whether to display letter or numeric grade
    public static void getEquiv(double ave, char choice) {
        switch (choice) {
            case 'L': case 'l': {
                System.out.print("Letter Grade is:   ");
                if (ave >= 90) {
                    System.out.println("A");
                } else if (ave >= 83) {
                    System.out.println("B");
                } else if (ave >= 75) {
                    System.out.println("C");
                } else if (ave >= 60) {
                    System.out.println("D");
                } else {
                    System.out.println("F");
                }
                break; //exit case
            }

            case 'N' : case 'n': {
                System.out.print("Numeric Grade is:    ");
                if (ave >= 96) {
                    System.out.println("4.00");
                } else if (ave >= 90) {
                    System.out.println("3.50");
                } else if (ave >= 84) {
                    System.out.println("3.00");
                } else if (ave >= 77) {
                    System.out.println("2.50");
                } else if (ave >= 70) {
                    System.out.println("2.00");
                } else if (ave >= 69) {
                    System.out.println("1.00");
            }
				break; //exit case
                }
            default: {
                System.out.println("No Match!!!");
				break;
            }
        }
    }
    // Method 4: Display the report summary
     public static void displayResult(double ave, char choice) {
        System.out.println("Report Summary");
        System.out.printf("%-20s%.2f%n", "Average:", ave);
        System.out.printf("%-20s%s%n", "Remarks", getRemarks(ave));
        getEquiv(ave, choice);
    }

    //Call to method
    public static void main(String[] args) {
    //Use Scanner class to input student's info, grades, and L or N.
    Scanner sc = new Scanner(System.in);   
    System.out.println("------------------------------");
    System.out.printf("%-20s", "Student Number: ");
    String num = sc.nextLine();
    System.out.printf("%-20s","Student Name:");
    String name = sc.nextLine();
    System.out.printf("%-20s","Course: ");
    String cou = sc.nextLine();
    System.out.printf("%-20s","Year Level: ");
    String year = sc.nextLine();

    System.out.println("------------------------------");
    System.out.printf("%-20s","Enter Grade 1: ");
    double n1 = sc.nextDouble();
    System.out.printf("%-20s","Enter Grade 2: ");
    double n2 = sc.nextDouble();
    System.out.printf("%-20s","Enter Grade 3: ");
    double n3 = sc.nextDouble();
    
    System.out.println("------------------------------");
    System.out.println("Display Letter Grade of Numeric Grade [L|N]?");
    char choice = sc.next().charAt(0);
    //Display student's information
    studInfo(num, name, cou, year);
    System.out.println("------------------------------");
    //Display the report summary
    double average = getAverage(n1, n2, n3);
    displayResult(average, choice);
    
    sc.close();
    }
}
