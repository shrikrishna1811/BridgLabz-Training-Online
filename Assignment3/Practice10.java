
import java.util.Scanner;

public class Practice10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        if(number <= 0){
            System.out.println("Invalid input. Enter a positive integer.");
            return;
        }

        // Creating String array
        String[] result = new String[number + 1];

        // Storing FizzBuzz results
        for(int i = 0; i <= number; i++){

            if(i % 3 == 0 && i % 5 == 0){
                result[i] = "FizzBuzz";
            }
            else if(i % 3 == 0){
                result[i] = "Fizz";
            }
            else if(i % 5 == 0){
                result[i] = "Buzz";
            }
            else{
                result[i] = String.valueOf(i);
            }
        }

        // Displaying results
        for(int i = 0; i <= number; i++){
            System.out.println("Position " + (i + 1) + " = " + result[i]);
        }

        sc.close();
    }
}
