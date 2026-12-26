import java.util.Scanner;

public class Practice32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.print("Enter the power: ");
        int power = sc.nextInt();

        int result = 1;
        int counter = 0;

        if(number > 0 && power >= 0) {

            while(counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println(number + " raised to power " + power + " is: " + result);
        }
        else {
            System.out.println("Please enter a positive number and non-negative power.");
        }
    }
}