import java.util.Scanner;

public class Practice27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int greatestFactor = 1;

        if(number > 1) {
            for(int i = number - 1; i >= 1; i--) {

                if(number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("Greatest factor of " + number + " except itself is: " + greatestFactor);
        }
        else {
            System.out.println("Please enter a number greater than 1.");
        }
    }
}