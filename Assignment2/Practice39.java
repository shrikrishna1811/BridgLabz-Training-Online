import java.util.Scanner;

public class Practice39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get weight and height
        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        // Step 2: Convert height from cm to meters
        double heightInMeter = height / 100;

        // Step 3: Calculate BMI
        double bmi = weight / (heightInMeter * heightInMeter);

        // Step 4: Check weight status
        if(weight > 0 && height > 0) {

            System.out.println("BMI: " + bmi);

            if(bmi < 18.5) {
                System.out.println("Status: Underweight");
            }
            else if(bmi < 25) {
                System.out.println("Status: Normal");
            }
            else if(bmi < 40) {
                System.out.println("Status: Overweight");
            }
            else {
                System.out.println("Status: Obese");
            }
        }
        else {
            System.out.println("Please enter valid positive weight and height.");
        }
    }
}