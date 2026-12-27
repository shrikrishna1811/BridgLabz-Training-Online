
import java.util.Scanner;

public class Practice3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        int[] table = new int[10];

        // Storing multiplication results in array
        for(int i = 1; i <= 10; i++){
            table[i - 1] = number * i;
        }

        // Printing multiplication table
        for(int i = 1; i <= 10; i++){
            System.out.println(number + " * " + i + " = " + table[i - 1]);
        }

        sc.close();
    }
}
