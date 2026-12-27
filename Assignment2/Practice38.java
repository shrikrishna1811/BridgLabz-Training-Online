import java.util.Scanner;

public class Practice38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get input
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Step 2: Initialize count
        int count = 0;

        // Step 3: Repeat until number becomes 0
        while(number != 0) {

            // Step 4: Remove the last digit
            number = number / 10;

            // Step 5: Increase count
            count++;
        }

        // Step 6: Display the count
        System.out.println("Number of digits: " + count);
    }
}