
import java.util.Scanner;

public class Practice11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] salary = new double[10];
        double[] years = new double[10];

        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Taking input for 10 employees
        for(int i = 0; i < 10; i++){

            System.out.print("Enter salary of employee " + (i + 1) + ": ");
            salary[i] = sc.nextDouble();

            System.out.print("Enter years of service: ");
            years[i] = sc.nextDouble();

            // Checking invalid input
            if(salary[i] <= 0 || years[i] < 0){
                System.out.println("Invalid input. Enter details again.");
                i--;
            }
        }

        // Calculating bonus and new salary
        for(int i = 0; i < 10; i++){

            if(years[i] > 5){
                bonus[i] = salary[i] * 0.05;
            }
            else{
                bonus[i] = salary[i] * 0.02;
            }

            newSalary[i] = salary[i] + bonus[i];

            totalBonus = totalBonus + bonus[i];
            totalOldSalary = totalOldSalary + salary[i];
            totalNewSalary = totalNewSalary + newSalary[i];
        }

        // Displaying employee details
        System.out.println("\nEmployee Details:");

        for(int i = 0; i < 10; i++){

            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary: " + salary[i]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
            System.out.println();
        }

        // Displaying totals
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        sc.close();
    }
}
