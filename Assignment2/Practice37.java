import java.util.Scanner;

public class Practice37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Step 2: Initialize variables
        int sum = 0;
        int originalNumber = number;

        // Step 3: Extract each digit
        while(originalNumber != 0) {

            // Get the last digit
            int digit = originalNumber % 10;

            // Find cube of the digit and add to sum
            sum = sum + (digit * digit * digit);

            // Remove the last digit
            originalNumber = originalNumber / 10;
        }

        // Step 4: Compare sum with original number
        if(number == sum) {
            System.out.println(number + " is an Armstrong Number");
        }
        else {
            System.out.println(number + " is not an Armstrong Number");
        }
    }
}