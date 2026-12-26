import java.util.Scanner;

public class Practice12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if(number > 0){

            // Sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Sum using while loop
            int i = 1;
            int loopSum = 0;

            while(i <= number){
                loopSum = loopSum + i;
                i++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);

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