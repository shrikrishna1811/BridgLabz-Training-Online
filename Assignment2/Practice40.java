import java.util.Scanner;

public class Practice40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Step 2: Initialize variables
        int sum = 0;
        int originalNumber = number;

        // Step 3: Access each digit
        while(originalNumber != 0) {

            // Get the last digit
            int digit = originalNumber % 10;

            // Add digit to sum
            sum = sum + digit;

            // Remove the last digit
            originalNumber = originalNumber / 10;
        }

        // Step 4: Check Harshad Number
        if(number > 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        }
        else {
            System.out.println(number + " is not a Harshad Number");
        }
    }
}