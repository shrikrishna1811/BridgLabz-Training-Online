import java.util.Scanner;

public class Practice13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if(number > 0){

            // Sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Sum using for loop
            int loopSum = 0;

            for(int i = 1; i <= number; i++){
                loopSum = loopSum + i;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);

            // Compare both results
            if(formulaSum == loopSum){
                System.out.println("Both computations are correct.");
            }
            else{
                System.out.println("Both computations are not correct.");
            }
        }
        else{
            System.out.println("The number " + number + " is not a natural number.");
        }
    }
}