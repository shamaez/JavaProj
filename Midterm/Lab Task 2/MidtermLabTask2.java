import java.util.Scanner;

public class MidtermLabTask2 {
     public static void main(String[] args) {
        // Create a 3D array: 2 sections, 3 students, 3 subjects
        int[][][] arr = new int[2][3][3];
        String[] subject = {"Java", "Database", "Networking"};
        // Create Scanner to accept inputs from user
        Scanner input = new Scanner(System.in);

        // Loop for input, student average, and section average
        for (int sec = 0; sec < arr.length; sec++) 
        {
            System.out.println("SECTION " + (sec + 1));
            System.out.println("----------------------");

            double sectionTotal = 0;

            for (int stud = 0; stud < arr[sec].length; stud++) {
                System.out.println("Student " + (stud + 1));
                int studentSum = 0;

                for (int grade = 0; grade < arr[sec][stud].length; grade++) {
                    // Display subjects
                    System.out.printf("%-14s: ", subject[grade]);
                    arr[sec][stud][grade] = input.nextInt();
                    studentSum += arr[sec][stud][grade];
                }

                // Formula for student average
                double studentAve = studentSum / (double) arr[sec][stud].length;
                sectionTotal += studentAve;
                // Display student average
                System.out.printf("Student Average: %.2f\n\n", studentAve);
            }

            // Formula for section average
            double sectionAvg = sectionTotal / arr[sec].length;
            // Display section average
            System.out.printf("Section Average: %.2f\n\n", sectionAvg);
        }
        input.close();
    }
}
