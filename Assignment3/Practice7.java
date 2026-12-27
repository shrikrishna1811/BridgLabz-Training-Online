
import java.util.Scanner;

public class Practice7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        // Checking natural number
        if(number <= 0){
            System.out.println("Invalid input. Enter a natural number.");
            return;
        }

        // Creating odd and even arrays
        int[] odd = new int[number / 2 + 1];
        int[] even = new int[number / 2 + 1];

        int oddIndex = 0;
        int evenIndex = 0;

        // Separating odd and even numbers
        for(int i = 1; i <= number; i++){

            if(i % 2 == 0){
                even[evenIndex] = i;
                evenIndex++;
            }
            else{
                odd[oddIndex] = i;
                oddIndex++;
            }
        }

        // Printing odd numbers
        System.out.println("Odd numbers:");

        for(int i = 0; i < oddIndex; i++){
            System.out.print(odd[i] + " ");
        }

        // Printing even numbers
        System.out.println("\nEven numbers:");

        for(int i = 0; i < evenIndex; i++){
            System.out.print(even[i] + " ");
        }

        sc.close();
    }
}
