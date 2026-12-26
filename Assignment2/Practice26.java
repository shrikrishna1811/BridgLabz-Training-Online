import java.util.Scanner;

public class Practice26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if(number > 0) {
            System.out.println("Factors of " + number + " are:");

            int counter = 1;

            while(counter < number) {
                if(number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }

            // Print the number itself
            System.out.println(number);
        }
        else {
            System.out.println("Please enter a positive integer.");
        }
    }
}