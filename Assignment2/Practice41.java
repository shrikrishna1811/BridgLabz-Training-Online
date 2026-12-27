import java.util.Scanner;

public class Practice41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Step 2: Initialize sum
        int sum = 0;

        // Step 3: Find all proper divisors
        if(number > 0) {
            for(int i = 1; i < number; i++) {

                // Step 4: Check divisibility
                if(number % i == 0) {
                    sum = sum + i;
                }
            }

            // Step 5: Check abundant number
            if(sum > number) {
                System.out.println(number + " is an Abundant Number");
            }
            else {
                System.out.println(number + " is not an Abundant Number");
            }
        }
        else {
            System.out.println("Please enter a positive integer.");
        }
    }
}