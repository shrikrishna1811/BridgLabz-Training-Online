import java.util.Scanner;

public class Practice15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if(number >= 0){
            int factorial = 1;

            for(int i = 1; i <= number; i++){
                factorial = factorial * i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        }
        else{
            System.out.println("The number " + number + " is not a natural number.");
        }
    }
}