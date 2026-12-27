import java.util.Scanner;

public class Practice19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Creating arrays
        int[][] marks = new int[n][3];
        double[] percentage = new double[n];
        char[] grade = new char[n];

        // Taking marks input
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter marks of Student " + (i + 1));

            for (int j = 0; j < 3; j++) {

                if (j == 0) {
                    System.out.print("Enter Physics marks: ");
                } 
                else if (j == 1) {
                    System.out.print("Enter Chemistry marks: ");
                } 
                else {
                    System.out.print("Enter Maths marks: ");
                }

                marks[i][j] = sc.nextInt();

                if (marks[i][j] < 0) {
                    System.out.println("Invalid marks. Enter again.");
                    j--;
                }
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < n; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = 'A';
            }
            else if (percentage[i] >= 70) {
                grade[i] = 'B';
            }
            else if (percentage[i] >= 60) {
                grade[i] = 'C';
            }
            else if (percentage[i] >= 50) {
                grade[i] = 'D';
            }
            else if (percentage[i] >= 40) {
                grade[i] = 'E';
            }
            else {
                grade[i] = 'R';
            }
        }

        // Display results
        System.out.println("\nStudent Results");

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}